package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxWeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.OptIn
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.CitasViewModel
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitasScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: CitasViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val strCitas = stringResource(id = com.servicioelectricista.app.R.string.citas)
    val strServicios = stringResource(id = com.servicioelectricista.app.R.string.servicios)
    val strNuevoCliente = stringResource(id = com.servicioelectricista.app.R.string.nuevo_cliente)
    val strAgenda = stringResource(id = com.servicioelectricista.app.R.string.agenda)
    val strTodas = stringResource(id = com.servicioelectricista.app.R.string.todas)
    val strPendientes = stringResource(id = com.servicioelectricista.app.R.string.pendientes)
    val strAceptadas = stringResource(id = com.servicioelectricista.app.R.string.aceptadas)
    val strCompletadas = stringResource(id = com.servicioelectricista.app.R.string.completadas)
    val strSinCitas = stringResource(id = com.servicioelectricista.app.R.string.sin_citas)
    val strAceptar = stringResource(id = com.servicioelectricista.app.R.string.aceptar)
    val strCompletar = stringResource(id = com.servicioelectricista.app.R.string.completar)
    val strCancelar = stringResource(id = com.servicioelectricista.app.R.string.cancelar)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strCitas) },
                actions = {
                    IconButton(onClick = { navController.navigate(Screens.Servicios) }) {
                        Icon(
                            imageVector = List,
                            contentDescription = strServicios
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            androidx.compose.material3.FloatingActionButton(
                onClick = { navController.navigate(Screens.Clientes) },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Add,
                    contentDescription = strNuevoCliente
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).fillMaxWeight()) {
            Text(
                text = strAgenda,
                style = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
            ) {
                Button(
                    onClick = { viewModel.cambiarFiltro("TODAS") },
                    colors = if (uiState.filtroEstado == "TODAS") ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.width(100.dp)
                ) {
                    Text(text = strTodas)
                }
                Button(
                    onClick = { viewModel.cambiarFiltro("PENDIENTE") },
                    colors = if (uiState.filtroEstado == "PENDIENTE") ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.width(100.dp)
                ) {
                    Text(text = strPendientes)
                }
                Button(
                    onClick = { viewModel.cambiarFiltro("ACEPTADA") },
                    colors = if (uiState.filtroEstado == "ACEPTADA") ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.width(100.dp)
                ) {
                    Text(text = strAceptadas)
                }
                Button(
                    onClick = { viewModel.cambiarFiltro("COMPLETADA") },
                    colors = if (uiState.filtroEstado == "COMPLETADA") ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.width(100.dp)
                ) {
                    Text(text = strCompletadas)
                }
            }

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                uiState.mensaje?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                if (uiState.citas.isEmpty()) {
                    Text(
                        text = strSinCitas,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 24.dp)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWeight()
                    ) {
                        items(items = uiState.citas, key = { it.cita.id }) { citaDetalle ->
                            CitaItemAdmin(
                                context = context,
                                cita = citaDetalle,
                                onClick = { navController.navigate("${Screens.CitaDetail}/${citaDetalle.cita.id}") },
                                onAceptar = { viewModel.aceptarCita(citaDetalle.cita.id) },
                                onCompletar = { viewModel.completarCita(citaDetalle.cita.id) },
                                onCancelar = { viewModel.cancelarCita(citaDetalle.cita.id) },
                                onEliminar = { viewModel.eliminarCita(citaDetalle.cita.id) },
                                strAceptar = strAceptar,
                                strCompletar = strCompletar,
                                strCancelar = strCancelar
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitaItemAdmin(
    context: android.content.Context,
    cita: com.servicioelectricista.app.domain.model.CitaConDetalle,
    onClick: () -> Unit,
    onAceptar: () -> Unit,
    onCompletar: () -> Unit,
    onCancelar: () -> Unit,
    onEliminar: () -> Unit,
    strAceptar: String,
    strCompletar: String,
    strCancelar: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = androidx.compose.foundation.layout.RowScope.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = cita.clienteNombre, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = cita.clienteDireccion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Text(
                    text = "${cita.servicioNombre} · ${cita.servicioPrecio.toString()}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row(
                modifier = Modifier.padding(start = 8.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
            ) {
                when (cita.cita.estado) {
                    "PENDIENTE" -> {
                        Button(onClick = onAceptar, colors = ButtonDefaults.outlinedButtonColors()) {
                            Text(text = strAceptar)
                        }
                        Button(onClick = onCancelar, colors = ButtonDefaults.outlinedButtonColors()) {
                            Text(text = strCancelar)
                        }
                    }
                    "ACEPTADA" -> {
                        Button(onClick = onCompletar, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)) {
                            Text(text = strCompletar)
                        }
                        Button(onClick = onCancelar, colors = ButtonDefaults.outlinedButtonColors()) {
                            Text(text = strCancelar)
                        }
                    }
                    else -> Text(
                        text = cita.cita.estado,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onEliminar) {
                    Icon(
                        imageVector = Delete,
                        contentDescription = null
                    )
                }
            }
        }
    }
}
// FIX_20261228
