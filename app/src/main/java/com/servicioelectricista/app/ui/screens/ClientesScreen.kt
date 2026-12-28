package com.servicioelectricista.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxWeight
import androidx.compose.foundation.layout.padding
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
import androidx.hilt.navigation.compose.hiltViewModel
import com.servicioelectricista.app.ui.navigation.Screens
import com.servicioelectricista.app.ui.viewmodel.ClientesViewModel
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.People

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientesScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: ClientesViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    val strClientes = stringResource(id = com.servicioelectricista.app.R.string.clientes)
    val strNuevoCliente = stringResource(id = com.servicioelectricista.app.R.string.nuevo_cliente)
    val strListado = stringResource(id = com.servicioelectricista.app.R.string.listado_clientes)
    val strSinClientes = stringResource(id = com.servicioelectricista.app.R.string.sin_clientes)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strClientes) },
                actions = {
                    IconButton(onClick = { navController.navigate("${Screens.ClienteForm}/0") }) {
                        Icon(
                            imageVector = People,
                            contentDescription = strNuevoCliente
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            androidx.compose.material3.FloatingActionButton(
                onClick = { navController.navigate("${Screens.ClienteForm}/0") },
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
            Text(text = strListado, style = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold))

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                uiState.mensaje?.let {
                    Text(text = it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp))
                }

                if (uiState.clientes.isEmpty()) {
                    Text(
                        text = strSinClientes,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 24.dp)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWeight()
                    ) {
                        items(items = uiState.clientes, key = { it.id }) { cliente ->
                            ClienteItem(
                                cliente = cliente,
                                onClick = { navController.navigate("${Screens.ClienteForm}/${cliente.id}") },
                                onEliminar = { viewModel.eliminar(cliente.id) }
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
fun ClienteItem(
    cliente: com.servicioelectricista.app.domain.model.Cliente,
    onClick: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = androidx.compose.foundation.layout.RowScope.Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = cliente.nombre, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = cliente.telefono,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Text(
                    text = cliente.direccion,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1
                )
            }
            Row(
                modifier = Modifier.padding(start = 8.dp),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
            ) {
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
