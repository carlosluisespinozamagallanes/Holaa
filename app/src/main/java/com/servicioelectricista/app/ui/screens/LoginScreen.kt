package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.LoginViewModel

@Composable
fun LoginScreen(navController: androidx.navigation.compose.NavHostController) {
    val context = LocalContext.current
    val viewModel: LoginViewModel = hiltViewModel()
    val uiState by viewModel.uiState

    // Regla: stringResource y colorScheme leídos fuera de callbacks.
    val appName = stringResource(id = com.servicioelectricista.app.R.string.app_name, context = context)
    val color = MaterialTheme.colorScheme

    Scaffold(
        topBar = { TopAppBar(title = { Text(appName) }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = appName,
                style = androidx.compose.material3.TextStyle(
                    fontSize = 32.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                ),
                color = color.primary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.login_subtitle, context = context),
                style = MaterialTheme.typography.body,
                color = color.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = stringResource(id = com.servicioelectricista.app.R.string.perfil_electricista, context = context),
                        style = MaterialTheme.typography.h2,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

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
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.email ?: "",
                        onValueChange = { viewModel.onEmailChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.email, context = context)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.especialidades,
                        onValueChange = { viewModel.onEspecialidadesChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.especialidades, context = context)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.zonaCobertura,
                        onValueChange = { viewModel.onZonaCoberturaChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.zona_cobertura, context = context)) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )
                    TextField(
                        value = uiState.tarifaHora,
                        onValueChange = { viewModel.onTarifaHoraChanged(it) },
                        label = { Text(stringResource(id = com.servicioelectricista.app.R.string.tarifa_hora, context = context)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                    )

                    uiState.error?.let { error ->
                        Text(text = error, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 12.dp))
                    }

                    Button(
                        onClick = { viewModel.registrar() },
                        enabled = !uiState.isLoading,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = color.primary)
                    ) {
                        if (uiState.isLoading) {
                            Text(text = stringResource(id = com.servicioelectricista.app.R.string.guardando, context = context))
                        } else {
                            Text(text = stringResource(id = com.servicioelectricista.app.R.string.registrar, context = context))
                        }
                    }
                }
            }

            if (uiState.isRegistered) {
                Text(
                    text = stringResource(id = com.servicioelectricista.app.R.string.ya_registrado, context = context),
                    style = MaterialTheme.typography.caption,
                    modifier = Modifier.padding(top = 16.dp)
                )
                Button(
                    onClick = { navController.navigate(Screens.Dashboard) },
                    modifier = Modifier.padding(top = 8.dp),
                    colors = ButtonDefaults.outlinedButtonColors()
                ) {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.ir_al_panel, context = context))
                }
            }
        }
    }
}
