package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import com.servicioelectricista.app.ui.components.KpiCard
import com.servicioelectricista.app.ui.components.formatCurrency
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavHostController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    val appName = stringResource(id = com.servicioelectricista.app.R.string.app_name)
    val strPerfil = stringResource(id = com.servicioelectricista.app.R.string.perfil)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(appName) },
                actions = {
                    IconButton(onClick = { navController.navigate(Screens.Perfil) }) {
                        Icon(
                            imageVector = Icons.Filled.AccountCircle,
                            contentDescription = strPerfil
                        )
                    }
                }
            )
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
                text = stringResource(id = com.servicioelectricista.app.R.string.panel),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.resumen_dia),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KpiCard(
                    title = stringResource(id = com.servicioelectricista.app.R.string.citas_hoy),
                    value = uiState.citasHoy.size.toString(),
                    icon = Icons.Filled.CalendarToday,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                KpiCard(
                    title = stringResource(id = com.servicioelectricista.app.R.string.pendientes),
                    value = uiState.citasPendientes.toString(),
                    icon = Icons.Filled.AccessTime,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            KpiCard(
                title = stringResource(id = com.servicioelectricista.app.R.string.ingresos_mes),
                value = formatCurrency(uiState.ingresosMes),
                icon = Icons.Filled.AttachMoney,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.citas_hoy_lista),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
            )

            if (uiState.citasHoy.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyState(
                        text = stringResource(id = com.servicioelectricista.app.R.string.sin_citas_hoy),
                        icon = Icons.Filled.Info
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items = uiState.citasHoy, key = { it.cita.id }) { citaDetalle ->
                        CitaResumenItem(
                            cita = citaDetalle,
                            onClick = { navController.navigate(Screens.citaDetailRoute(citaDetalle.cita.id)) },
                            formatearFecha = viewModel::formatearFecha
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { navController.navigate(Screens.Citas) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = stringResource(id = com.servicioelectricista.app.R.string.ver_todas_citas),
                        maxLines = 1
                    )
                }
                OutlinedButton(
                    onClick = { navController.navigate(Screens.Servicios) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = stringResource(id = com.servicioelectricista.app.R.string.gestionar_servicios),
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun CitaResumenItem(
    cita: CitaConDetalle,
    onClick: () -> Unit,
    formatearFecha: (Long) -> String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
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
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            EstadoBadge(estado = cita.cita.estado)
        }
    }
}
