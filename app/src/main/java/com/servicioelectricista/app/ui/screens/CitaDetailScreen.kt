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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import com.servicioelectricista.app.ui.viewmodel.CitaDetailViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack as ArrowBackIcon
import androidx.compose.material.icons.filled.Payment as PaymentIcon
import androidx.compose.material.icons.filled.AccessTime as AccessTimeIcon

@Composable
fun CitaDetailScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: CitaDetailViewModel,
    citaId: String?
) {
    val context = LocalContext.current
    val uiState = viewModel.uiState.collectAsState().value

    val strDetalle = stringResource(id = com.servicioelectricista.app.R.string.detalle_cita)
    val strPagar = stringResource(id = com.servicioelectricista.app.R.string.registrar_pago)
    val strMonto = stringResource(id = com.servicioelectricista.app.R.string.monto)
    val strMetodo = stringResource(id = com.servicioelectricista.app.R.string.metodo_pago)

    if (citaId == null) {
        Scaffold(topBar = { TopAppBar(title = { Text(strDetalle) }) }) {
            Text(
                text = stringResource(id = com.servicioelectricista.app.R.string.cita_no_encontrada),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp)
            )
        }
        return
    }

    viewModel.cargarCita(citaId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strDetalle) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = ArrowBackIcon,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            uiState.cita?.let { detalle ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    elevation = CardDefaults.cardElevation(default = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = detalle.clienteNombre,
                            style = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                        )
                        Text(
                            text = detalle.servicioNombre,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = detalle.clienteDireccion,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Text(
                            text = "Estado: ${detalle.cita.estado}",
                            style = MaterialTheme.typography.labelLarge,
                            color = when (detalle.cita.estado) {
                                "COMPLETADA" -> androidx.compose.ui.graphics.Color(0xFF2E7D32)
                                "PENDIENTE", "ACEPTADA" -> MaterialTheme.colorScheme.primary
                                "CANCELADA" -> MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        Text(
                            text = "Monto: ${detalle.cita.monto.toString()}",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }

                Text(
                    text = stringResource(id = com.servicioelectricista.app.R.string.pagos),
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                if (detalle.pagos.isEmpty()) {
                    Text(
                        text = stringResource(id = com.servicioelectricista.app.R.string.sin_pagos),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                    ) {
                        items(items = detalle.pagos, key = { it.id }) { pago ->
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = pago.monto.toString(),
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = pago.metodo,
                                    style = MaterialTheme.typography.caption,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = pago.estado,
                                    style = MaterialTheme.typography.caption,
                                    color = androidx.compose.ui.graphics.Color(0xFF2E7D32)
                                )
                            }
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(default = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = strPagar, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 12.dp))
                        TextField(
                            value = uiState.montoPago,
                            onValueChange = { viewModel.onMontoPagoChanged(it) },
                            label = { Text(strMonto) },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                        )
                        Text(text = strMetodo, style = MaterialTheme.typography.caption, modifier = Modifier.padding(bottom = 8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("EFECTIVO", "TARJETA", "TRANSFERENCIA", "YAPE", "PLIN").forEach { metodo ->
                                Button(
                                    onClick = { viewModel.onMetodoPagoChanged(metodo) },
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (uiState.metodoPago == metodo) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                                    )
                                ) {
                                    Text(text = metodo)
                                }
                            }
                        }
                        Button(
                            onClick = { viewModel.registrarPago() },
                            enabled = uiState.montoPago.toDoubleOrNull() != null,
                            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text(text = strPagar)
                        }
                        uiState.mensaje?.let {
                            Text(text = it, style = MaterialTheme.typography.caption, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp))
                        }
                    }
                }
            }
        }
    }
}
