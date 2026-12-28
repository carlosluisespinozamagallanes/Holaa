package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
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
import com.servicioelectricista.app.ui.viewmodel.DashboardViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.NavigateNext as NavigateNextIcon
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val appName = stringResource(id = com.servicioelectricista.app.R.string.app_name)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(appName) },
                actions = {
                    IconButton(onClick = { navController.navigate(Screens.Perfil) }) {
                        Icon(
                            imageVector = Icons.Filled.AccountCircle,
                            contentDescription = stringResource(id = com.servicioelectricista.app.R.string.perfil)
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
                text = stringResource(id = com.servicioelectricista.app.R.string.panel),
                style = TextStyle(
                    fontSize = 28.sp, fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.resumen_dia),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            ) {
                ResumenTarjeta(
                    titulo = stringResource(id = com.servicioelectricista.app.R.string.citas_hoy),
                    valor = uiState.citasHoy.size.toString(),
                    icon = Icons.Filled.CalendarToday,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                ResumenTarjeta(
                    titulo = stringResource(id = com.servicioelectricista.app.R.string.pendientes),
                    valor = uiState.citasPendientes.toString(),
                    icon = Icons.Filled.AccessTime,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
                ResumenTarjeta(
                    titulo = stringResource(id = com.servicioelectricista.app.R.string.ingresos_mes),
                    valor = "${
                        java.text.NumberFormat.getCurrencyInstance(java.util.Locale.getDefault())
                            .format(uiState.ingresosMes)
                    }",
                    icon = Icons.Filled.AttachMoney,
                    color = androidx.compose.ui.graphics.Color(0xFF03A9F4),
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.citas_hoy_lista),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
            )

            if (uiState.citasHoy.isEmpty()) {
                Text(
                    text = stringResource(id = com.servicioelectricista.app.R.string.sin_citas_hoy),
                    style = MaterialTheme.typography.bodyMedium,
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
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.ver_todas_citas))
                }
                Button(
                    onClick = { navController.navigate(Screens.Servicios) },
                    colors = ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                ) {
                    Text(text = stringResource(id = com.servicioelectricista.app.R.string.gestionar_servicios))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumenTarjeta(
    titulo: String,
    valor: String,
    icon: ImageVector,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.padding(4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            androidx.compose.material3.Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.padding(12.dp)
            )
            Column(modifier = Modifier.weight(1f).padding(12.dp)) {
                Text(text = titulo, style = MaterialTheme.typography.bodySmall)
                Text(text = valor, style = MaterialTheme.typography.titleLarge?.let { it } ?: TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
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
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = cita.clienteNombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = cita.servicioNombre,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = formatearFecha(cita.cita.fechaHora),
                    style = MaterialTheme.typography.bodySmall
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
// FIX_20261228
