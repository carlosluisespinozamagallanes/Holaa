package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.ClienteFormViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack as ArrowBackIcon
import androidx.compose.material.icons.filled.Save as SaveIcon

@Composable
fun ClienteFormScreen(
    navController: androidx.navigation.compose.NavHostController,
    viewModel: ClienteFormViewModel,
    clienteId: String?
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState

    val strNuevo = stringResource(id = com.servicioelectricista.app.R.string.nuevo_cliente, context = context)

    viewModel.cargar(clienteId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (clienteId == null || clienteId == "0") strNuevo else stringResource(id = com.servicioelectricista.app.R.string.editar_cliente, context = context)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.guardar() }) {
                        Icon(
                            imageVector = Icons.Default.Save,
                            contentDescription = stringResource(id = com.servicioelectricista.app.R.string.guardar, context = context)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Card(modifier = Modifier.fillMaxWidth(), elevation = 1.dp) {
                Column(modifier = Modifier.padding(16.dp)) {
                    TextField(
                        value = uiState.nombre,
                        onValueChange = { viewModel.onNombreChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.nombre, context = context)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.telefono,
                        onValueChange = { viewModel.onTelefonoChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.telefono, context = context)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.email,
                        onValueChange = { viewModel.onEmailChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.email, context = context)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.direccion,
                        onValueChange = { viewModel.onDireccionChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.direccion, context = context)) },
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
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.guardando, context = context))
                } else {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.guardar, context = context))
                }
            }
        }
    }
}

