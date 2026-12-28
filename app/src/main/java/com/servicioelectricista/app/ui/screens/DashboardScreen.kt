package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.DashboardViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NavigateNext as NavigateNextIcon
// Regla: Icons desde androidx.compose.material.icons.Icons e ImageVector desde androidx.compose.ui.graphics.vector.ImageVector.
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun DashboardScreen(
    navController: androidx.navigation.compose.NavHostController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState

    val appName = stringResource(id = com.servicioelectricista.app.R.string.app_name, context = context)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(appName) },
                actions = {
                    IconButton(onClick = { navController.navigate(Screens.Perfil) }) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = stringResource(id = com.servicioelectricista.app.R.string.perfil, context = context)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
        ) {
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.panel, context = context),
                style = androidx.compose.material3.TextStyle(
                    fontSize = 28.sp, fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.resumen_dia, context = context),
                style = MaterialTheme.typography.body,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                ResumenTarjeta(
                    titulo = stringResource(id = com.servicioelectricista.app.R.string.citas_hoy, context = context),
                    valor = uiState.citasHoy.size.toString(),
                    icon = Icons.Default.CalendarToday,
                    color = MaterialTheme.colorScheme.primary
                )
                ResumenTarjeta(
                    titulo = stringResource(id = com.servicioelectricista.app.R.string.pendientes, context = context),
                    valor = uiState.citasPendientes.toString(),
                    icon = Icons.Default.AccessTime,
                    color = MaterialTheme.colorScheme.secondary
                )
                ResumenTarjeta(
                    titulo = stringResource(id = com.servicioelectricista.app.R.string.ingresos_mes, context = context),
                    valor = "${
                        java.text.NumberFormat.getCurrencyInstance(java.util.Locale.getDefault())
                            .format(uiState.ingresosMes)
                    }",
                    icon = Icons.Default.AttachMoney,
                    color = androidx.compose.ui.graphics.Color(0xFF03A9F4)
                )
            }

            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.citas_hoy_lista, context = context),
                style = MaterialTheme.typography.h2,
                modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
            )

            if (uiState.citasHoy.isEmpty()) {
                Text(
                    text = stringResource(id = com.servicioelectricista.app.R.string.sin_citas_hoy, context = context),
                    style = MaterialTheme.typography.body,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    state = rememberLazyListState()
                ) {
                    items(items = uiState.citasHoy, key = { it.cita.id }) { citaDetalle ->
                        CitaResumenItem(
                            cita = citaDetalle,
                            onClick = { navController.navigate("${Screens.CitaDetail}/${citaDetalle.cita.id}") },
                            formatearFecha = viewModel::formatearFecha
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { navController.navigate(Screens.Citas) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.ver_todas_citas, context = context))
                }
                Button(
                    onClick = { navController.navigate(Screens.Servicios) },
                    colors = ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                ) {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.gestionar_servicios, context = context))
                }
            }
        }
    }
}

@Composable
fun ResumenTarjeta(
    titulo: String,
    valor: String,
    icon: ImageVector,
    color: androidx.compose.ui.graphics.Color
) {
    Card(
        modifier = Modifier.weight(1f).padding(4.dp),
        elevation = 2.dp
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = androidx.compose.foundation.layout.RowModifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = androidx.compose.foundation.layout.RowScope Modifier.padding(12.dp)
            )
            Column(modifier = Modifier.weight(1f).padding(12.dp)) {
                Text(text = titulo, style = MaterialTheme.typography.caption)
                Text(text = valor, style = MaterialTheme.typography.titleLarge?.let { it } ?: androidx.compose.material3.TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold))
            }
        }
    }
}

@Composable
fun CitaResumenItem(
    cita: com.servicioelectricista.app.domain.model.CitaConDetalle,
    onClick: () -> Unit,
    formatearFecha: (Long) -> String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .clickable { onClick() },
        elevation = 1.dp
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = androidx.compose.foundation.layout.RowModifier.padding(12.dp),
            verticalAlignment = androidx.compose.foundation.layout.RowScope.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cita.clienteNombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = cita.servicioNombre,
                    style = MaterialTheme.typography.body,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = formatearFecha(cita.cita.fechaHora),
                    style = MaterialTheme.typography.caption
                )
            }
            Text(
                text = cita.cita.estado,
                style = MaterialTheme.typography.labelLarge,
                color = when (cita.cita.estado) {
                    "COMPLETADA" -> androidx.compose.ui.graphics.Color(0xFF2E7D32)
                    "PENDIENTE", "ACEPTADA" -> MaterialTheme.colorScheme.primary
                    "CANCELADA" -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}
