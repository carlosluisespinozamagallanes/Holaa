package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.servicioelectricista.app.domain.model.CitaConDetalle
import com.servicioelectricista.app.ui.components.EmptyState
import com.servicioelectricista.app.ui.components.EstadoBadge
import com.servicioelectricista.app.ui.components.LoadingState
import com.servicioelectricista.app.ui.components.formatCurrency
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.CitasViewModel

private data class CitaFiltro(val estado: String, val labelRes: Int)

private val filtros = listOf(
    CitaFiltro("TODAS", com.servicioelectricista.app.R.string.todas),
    CitaFiltro("PENDIENTE", com.servicioelectricista.app.R.string.pendientes),
    CitaFiltro("ACEPTADA", com.servicioelectricista.app.R.string.aceptadas),
    CitaFiltro("COMPLETADA", com.servicioelectricista.app.R.string.completadas)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitasScreen(
    navController: NavHostController,
    viewModel: CitasViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val strCitas = stringResource(id = com.servicioelectricista.app.R.string.citas)
    val strNuevoCliente = stringResource(id = com.servicioelectricista.app.R.string.nuevo_cliente)
    val strAgenda = stringResource(id = com.servicioelectricista.app.R.string.agenda)
    val strSinCitas = stringResource(id = com.servicioelectricista.app.R.string.sin_citas)
    val strAceptar = stringResource(id = com.servicioelectricista.app.R.string.aceptar)
    val strCompletar = stringResource(id = com.servicioelectricista.app.R.string.completar)
    val strCancelar = stringResource(id = com.servicioelectricista.app.R.string.cancelar)

    Scaffold(
        topBar = { TopAppBar(title = { Text(strCitas) }) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screens.clienteFormRoute(0)) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = strNuevoCliente
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .padding(top = 8.dp)
        ) {
            Text(
                text = strAgenda,
                style = MaterialTheme.typography.headlineSmall
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filtros) { filtro ->
                    FilterChip(
                        selected = uiState.filtroEstado == filtro.estado,
                        onClick = { viewModel.cambiarFiltro(filtro.estado) },
                        label = { Text(stringResource(id = filtro.labelRes)) }
                    )
                }
            }

            if (uiState.isLoading) {
                LoadingState()
            } else {
                uiState.mensaje?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                if (uiState.citas.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        EmptyState(
                            text = strSinCitas,
                            icon = Icons.Filled.Info
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        contentPadding = PaddingValues(bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(items = uiState.citas, key = { it.cita.id }) { citaDetalle ->
                            CitaItemAdmin(
                                cita = citaDetalle,
                                onClick = { navController.navigate(Screens.citaDetailRoute(citaDetalle.cita.id)) },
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

@Composable
fun CitaItemAdmin(
    cita: CitaConDetalle,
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
            .clickable { onClick() },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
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
                        text = "${cita.servicioNombre} · ${formatCurrency(cita.servicioPrecio)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Spacer(modifier = Modifier.padding(start = 8.dp))
                EstadoBadge(estado = cita.cita.estado)
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                when (cita.cita.estado) {
                    "PENDIENTE" -> {
                        Button(
                            onClick = onAceptar,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(text = strAceptar)
                        }
                        OutlinedButton(
                            onClick = onCancelar,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(text = strCancelar)
                        }
                    }
                    "ACEPTADA" -> {
                        Button(
                            onClick = onCompletar,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(text = strCompletar)
                        }
                        OutlinedButton(
                            onClick = onCancelar,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(text = strCancelar)
                        }
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = onEliminar) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Eliminar cita",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
