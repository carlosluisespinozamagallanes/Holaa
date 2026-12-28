package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxWeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.OptIn
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.ClienteFormViewModel
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClienteFormScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: ClienteFormViewModel,
    clienteId: String?
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val strNuevo = stringResource(id = com.servicioelectricista.app.R.string.nuevo_cliente)

    viewModel.cargar(clienteId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (clienteId == null || clienteId == "0") strNuevo else stringResource(id = com.servicioelectricista.app.R.string.editar_cliente)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.guardar() }) {
                        Icon(
                            imageVector = Save,
                            contentDescription = stringResource(id = com.servicioelectricista.app.R.string.guardar)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).fillMaxWeight()) {
            Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    TextField(
                        value = uiState.nombre,
                        onValueChange = { viewModel.onNombreChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.nombre)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.telefono,
                        onValueChange = { viewModel.onTelefonoChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.telefono)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.email,
                        onValueChange = { viewModel.onEmailChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.email)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.direccion,
                        onValueChange = { viewModel.onDireccionChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.direccion)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                    )
                    uiState.error?.let {
                        Text(text = it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }

            Button(
                onClick = { viewModel.guardar() },
                enabled = !uiState.isLoading,
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                if (uiState.isLoading) {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.guardando))
                } else {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.guardar))
                }
            }
        }
    }
}
// FIX_20261228
