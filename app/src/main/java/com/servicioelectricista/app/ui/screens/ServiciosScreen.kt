package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.ServiciosViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add as AddIcon
import androidx.compose.material.icons.filled.Delete as DeleteIcon
import androidx.compose.material.icons.filled.List as ListIcon

@Composable
fun ServiciosScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: ServiciosViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val strServicios = stringResource(id = com.servicioelectricista.app.R.string.servicios)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strServicios) },
                actions = {
                    IconButton(onClick = { navController.navigate("${Screens.ServicioForm}/0") }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = stringResource(id = com.servicioelectricista.app.R.string.nuevo_servicio)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            androidx.compose.material3.FloatingActionButton(
                onClick = { navController.navigate("${Screens.ServicioForm}/0") },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(id = com.servicioelectricista.app.R.string.nuevo_servicio)
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).fillMaxWeight()) {
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.catalogo_servicios),
                style = androidx.compose.material3.TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold)
            )

            if (uiState.isLoading) {
                androidx.compose.material3.CircularProgressIndicator(
                    modifier = Modifier.align(alignment = Alignment.Center)
                )
            } else {
                uiState.mensaje?.let {
                    Text(text = it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
                }

                if (uiState.servicios.isEmpty()) {
                    Text(
                        text = stringResource(id = com.servicioelectricista.app.R.string.sin_servicios),
                        style = MaterialTheme.typography.body,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(alignment = Alignment.CenterHorizontally).padding(top = 24.dp)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWeight(1f)
                    ) {
                        items(items = uiState.servicios, key = { it.id }) { servicio ->
                            ServicioItem(
                                servicio = servicio,
                                onClick = { navController.navigate("${Screens.ServicioForm}/${servicio.id}") },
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
    servicio: com.servicioelectricista.app.domain.model.Servicio,
    onClick: () -> Unit,
    onToggle: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .clickable { onClick() },
        elevation = 1.dp
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = androidx.compose.foundation.layout.RowModifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = androidx.compose.foundation.layout.RowScope.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = servicio.nombre, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = servicio.descripcion,
                    style = MaterialTheme.typography.body,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Text(
                    text = "${servicio.precioBase.toString()} · ${servicio.duracionMinutos} min",
                    style = MaterialTheme.typography.caption
                )
            }
            Row(
                modifier = Modifier.padding(start = 8.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
            ) {
                IconButton(onClick = onToggle) {
                    Icon(
                        imageVector = if (servicio.activo) Icons.Default.CheckCircle else Icons.Default.CheckCircleOutline,
                        contentDescription = null,
                        tint = if (servicio.activo) androidx.compose.ui.graphics.Color(0xFF2E7D32) else null
                    )
                }
                IconButton(onClick = onEliminar) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null
                    )
                }
            }
        }
    }
}
