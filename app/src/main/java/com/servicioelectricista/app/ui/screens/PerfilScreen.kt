package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.PerfilViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack as ArrowBackIcon
import androidx.compose.material.icons.filled.Save as SaveIcon

@Composable
fun PerfilScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: PerfilViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val strPerfil = stringResource(id = com.servicioelectricista.app.R.string.perfil)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strPerfil) },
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
                            contentDescription = stringResource(id = com.servicioelectricista.app.R.string.guardar)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).fillMaxWeight()) {
            uiState.electricista?.let { e ->
                Card(modifier = Modifier.fillMaxWidth(), elevation = 1.dp) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = stringResource(id = com.servicioelectricista.app.R.string.datos_electricista),
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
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
                            value = uiState.especialidades,
                            onValueChange = { viewModel.onEspecialidadesChanged(it) },
                            label = { Text(stringResource(id = com.servicioelectricista.app.R.string.especialidades)) },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                        )
                        TextField(
                            value = uiState.zonaCobertura,
                            onValueChange = { viewModel.onZonaCoberturaChanged(it) },
                            label = { Text(stringResource(id = com.servicioelectricista.app.R.string.zona_cobertura)) },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                        )
                        TextField(
                            value = uiState.tarifaHora,
                            onValueChange = { viewModel.onTarifaHoraChanged(it) },
                            label = { Text(stringResource(id = com.servicioelectricista.app.R.string.tarifa_hora)) },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = androidx.compose.foundation.layout.RowScope.Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(id = com.servicioelectricista.app.R.string.disponible),
                                style = MaterialTheme.typography.body,
                                modifier = Modifier.weight(1f)
                            )
                            Switch(
                                checked = uiState.disponible,
                                onCheckedChange = { viewModel.onDisponibleChanged(it) }
                            )
                        }
                        uiState.error?.let {
                            Text(text = it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                        }
                        uiState.mensaje?.let {
                            Text(text = it, style = MaterialTheme.typography.caption, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp))
                        }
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
