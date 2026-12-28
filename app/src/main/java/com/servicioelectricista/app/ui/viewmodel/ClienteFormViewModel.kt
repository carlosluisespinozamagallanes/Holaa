package com.servicioelectricista.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicioelectricista.app.domain.model.Cliente
import com.servicioelectricista.app.domain.repository.ClienteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ClienteFormViewModel @Inject constructor(
    private val clienteRepository: ClienteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClienteFormUiState())
    val uiState: StateFlow<ClienteFormUiState> = _uiState.asStateFlow()

    // Id del cliente que se está editando (0 = nuevo cliente).
    private var editandoId: Int = 0

    data class ClienteFormUiState(
        val nombre: String = "",
        val telefono: String = "",
        val email: String = "",
        val direccion: String = "",
        val isLoading: Boolean = false,
        val error: String? = null
    )

    fun cargar(clienteId: String?) = viewModelScope.launch {
        val id = clienteId?.toIntOrNull() ?: -1
        if (id <= 0) {
            editandoId = 0
            return@launch
        }
        val cliente = clienteRepository.getById(id) ?: return@launch
        editandoId = id
        _uiState.update { it.copy(
            nombre = cliente.nombre,
            telefono = cliente.telefono,
            email = cliente.email.orEmpty(),
            direccion = cliente.direccion
        )}
    }

    fun onNombreChanged(t: String) = _uiState.update { it.copy(nombre = t) }
    fun onTelefonoChanged(t: String) = _uiState.update { it.copy(telefono = t) }
    fun onEmailChanged(t: String) = _uiState.update { it.copy(email = t) }
    fun onDireccionChanged(t: String) = _uiState.update { it.copy(direccion = t) }

    fun guardar() = viewModelScope.launch {
        _uiState.update { it.copy(error = null, isLoading = true) }
        try {
            if (uiState.value.nombre.isBlank() || uiState.value.telefono.isBlank() || uiState.value.direccion.isBlank()) {
                _uiState.update { it.copy(error = "Nombre, teléfono y dirección son obligatorios", isLoading = false) }
                return@launch
            }
            val cliente = Cliente(
                id = editandoId,
                nombre = uiState.value.nombre,
                telefono = uiState.value.telefono,
                email = uiState.value.email.ifBlank { null },
                direccion = uiState.value.direccion,
                fechaRegistro = System.currentTimeMillis()
            )
            if (editandoId > 0) {
                clienteRepository.update(cliente)
            } else {
                clienteRepository.insert(cliente)
            }
            _uiState.update { it.copy(isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(error = "Error al guardar: ${e.message}", isLoading = false) }
        }
    }
}
