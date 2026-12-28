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
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel
class ClientesViewModel @Inject constructor(
    private val clienteRepository: ClienteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClientesUiState())
    val uiState: StateFlow<ClientesUiState> = _uiState.asStateFlow()

    data class ClientesUiState(
        val clientes: List<Cliente> = emptyList(),
        val isLoading: Boolean = false,
        val mensaje: String? = null
    )

    init {
        cargar()
    }

    fun cargar() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        try {
            val clientes = clienteRepository.getAll().first()
            _uiState.update { it.copy(clientes = clientes, isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(mensaje = "Error al cargar clientes", isLoading = false) }
        }
    }

    fun guardar(cliente: Cliente) = viewModelScope.launch {
        if (cliente.id == 0) {
            clienteRepository.insert(cliente)
        } else {
            clienteRepository.update(cliente)
        }
        cargar()
    }

    fun eliminar(id: Int) = viewModelScope.launch {
        clienteRepository.delete(id)
        cargar()
    }
}
