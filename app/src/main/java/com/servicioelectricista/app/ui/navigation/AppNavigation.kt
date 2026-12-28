package com.servicioelectricista.app.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.servicioelectricista.app.ui.theme.ServicioElectricistaTheme
import com.servicioelectricista.app.ui.screens.CitaDetailScreen
import com.servicioelectricista.app.ui.screens.CitasScreen
import com.servicioelectricista.app.ui.screens.ClientesScreen
import com.servicioelectricista.app.ui.screens.ClienteFormScreen
import com.servicioelectricista.app.ui.screens.DashboardScreen
import com.servicioelectricista.app.ui.screens.LoginScreen
import com.servicioelectricista.app.ui.screens.PerfilScreen
import com.servicioelectricista.app.ui.screens.ServicioFormScreen
import com.servicioelectricista.app.ui.screens.ServiciosScreen
import com.servicioelectricista.app.ui.viewmodel.CitaDetailViewModel
import com.servicioelectricista.app.ui.viewmodel.ClientesViewModel
import com.servicioelectricista.app.ui.viewmodel.ClienteFormViewModel
import com.servicioelectricista.app.ui.viewmodel.DashboardViewModel
import com.servicioelectricista.app.ui.viewmodel.PerfilViewModel
import com.servicioelectricista.app.ui.viewmodel.ServicioFormViewModel
import com.servicioelectricista.app.ui.viewmodel.ServiciosViewModel
import com.servicioelectricista.app.ui.viewmodel.CitasViewModel
import com.servicioelectricista.app.ui.viewmodel.LoginViewModel

object Screens {
    const val Login = "login"
    const val Dashboard = "dashboard"
    const val Citas = "citas"
    const val CitaDetail = "citaDetail/{citaId}"
    const val Servicios = "servicios"
    const val ServicioForm = "servicioForm/{servicioId}"
    const val Clientes = "clientes"
    const val ClienteForm = "clienteForm/{clienteId}"
    const val Perfil = "perfil"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    ServicioElectricistaTheme {
        Scaffold { padding: PaddingValues ->
            NavHost(
                navController = navController,
                startDestination = Screens.Login,
                modifier = androidx.compose.ui.Modifier.padding(padding)
            ) {
                composable(Screens.Login) { LoginScreen(navController) }
                composable(Screens.Dashboard) {
                    val vm: DashboardViewModel = hiltViewModel()
                    DashboardScreen(navController, vm)
                }
                composable(Screens.Citas) {
                    val vm: CitasViewModel = hiltViewModel()
                    CitasScreen(navController, vm)
                }
                composable(Screens.CitaDetail) { backStackEntry ->
                    val citaId: String? = backStackEntry.arguments?.getString("citaId")
                    val vm: CitaDetailViewModel = hiltViewModel()
                    CitaDetailScreen(navController, vm, citaId)
                }
                composable(Screens.Servicios) {
                    val vm: ServiciosViewModel = hiltViewModel()
                    ServiciosScreen(navController, vm)
                }
                composable(Screens.ServicioForm) { backStackEntry ->
                    val servicioId: String? = backStackEntry.arguments?.getString("servicioId")
                    val vm: ServicioFormViewModel = hiltViewModel()
                    ServicioFormScreen(navController, vm, servicioId)
                }
                composable(Screens.Clientes) {
                    val vm: ClientesViewModel = hiltViewModel()
                    ClientesScreen(navController, vm)
                }
                composable(Screens.ClienteForm) { backStackEntry ->
                    val clienteId: String? = backStackEntry.arguments?.getString("clienteId")
                    val vm: ClienteFormViewModel = hiltViewModel()
                    ClienteFormScreen(navController, vm, clienteId)
                }
                composable(Screens.Perfil) {
                    val vm: PerfilViewModel = hiltViewModel()
                    PerfilScreen(navController, vm)
                }
            }
        }
    }
}
