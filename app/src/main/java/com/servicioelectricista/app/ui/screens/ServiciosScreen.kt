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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import com.servicioelectricista.app.domain.model.Servicio
import com.servicioelectricista.app.ui.components.EmptyState
import com.servicioelectricista.app.ui.components.LoadingState
import com.servicioelectricista.app.ui.components.formatCurrency
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.ServiciosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiciosScreen(
    navController: NavHostController,
    viewModel: ServiciosViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val strServicios = stringResource(id = com.servicioelectricista.app.R.string.servicios)
    val strNuevoServicio = stringResource(id = com.servicioelectricista.app.R.string.nuevo_servicio)

    Scaffold(
        topBar = { TopAppBar(title = { Text(strServicios) }) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screens.servicioFormRoute(0)) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = strNuevoServicio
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
                text = stringResource(id = com.servicioelectricista.app.R.string.catalogo_servicios),
                style = MaterialTheme.typography.headlineSmall
            )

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

                if (uiState.servicios.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        EmptyState(
                            text = stringResource(id = com.servicioelectricista.app.R.string.sin_servicios),
                            icon = Icons.Filled.Build
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        contentPadding = PaddingValues(top = 8.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(items = uiState.servicios, key = { it.id }) { servicio ->
                            ServicioItem(
                                servicio = servicio,
                                onClick = { navController.navigate(Screens.servicioFormRoute(servicio.id)) },
                                onToggle = { viewModel.toggleActivo(servicio) },
                                onEliminar = { viewModel.eliminar(servicio.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ServicioItem(
    servicio: Servicio,
    onClick: () -> Unit,
    onToggle: () -> Unit,
    onEliminar: () -> Unit
) {
    val activeColor = MaterialTheme.colorScheme.tertiary
    val inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = servicio.nombre, style = MaterialTheme.typography.titleMedium)
                if (servicio.descripcion.isNotBlank()) {
                    Text(
                        text = servicio.descripcion,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
                Spacer(modifier = Modifier.padding(top = 2.dp))
                Text(
                    text = "${formatCurrency(servicio.precioBase)} · ${servicio.duracionMinutos} min",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            Row(
                modifier = Modifier.padding(start = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                IconButton(onClick = onToggle) {
                    Icon(
                        imageVector = if (servicio.activo) Icons.Filled.CheckCircle else Icons.Filled.CheckCircleOutline,
                        contentDescription = if (servicio.activo) "Servicio activo" else "Servicio inactivo",
                        tint = if (servicio.activo) activeColor else inactiveColor
                    )
                }
                IconButton(onClick = onEliminar) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Eliminar servicio",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
