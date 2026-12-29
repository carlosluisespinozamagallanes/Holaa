package com.servicioelectricista.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.servicioelectricista.app.R
import com.servicioelectricista.app.ui.screens.CitaDetailScreen
import com.servicioelectricista.app.ui.screens.CitasScreen
import com.servicioelectricista.app.ui.screens.ClienteFormScreen
import com.servicioelectricista.app.ui.screens.ClientesScreen
import com.servicioelectricista.app.ui.screens.DashboardScreen
import com.servicioelectricista.app.ui.screens.LoginScreen
import com.servicioelectricista.app.ui.screens.PerfilScreen
import com.servicioelectricista.app.ui.screens.ServicioFormScreen
import com.servicioelectricista.app.ui.screens.ServiciosScreen
import com.servicioelectricista.app.ui.theme.ServicioElectricistaTheme
import com.servicioelectricista.app.ui.viewmodel.CitaDetailViewModel
import com.servicioelectricista.app.ui.viewmodel.CitasViewModel
import com.servicioelectricista.app.ui.viewmodel.ClienteFormViewModel
import com.servicioelectricista.app.ui.viewmodel.ClientesViewModel
import com.servicioelectricista.app.ui.viewmodel.DashboardViewModel
import com.servicioelectricista.app.ui.viewmodel.PerfilViewModel
import com.servicioelectricista.app.ui.viewmodel.ServicioFormViewModel
import com.servicioelectricista.app.ui.viewmodel.ServiciosViewModel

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

    fun citaDetailRoute(id: Int) = "citaDetail/$id"
    fun servicioFormRoute(id: Int) = "servicioForm/$id"
    fun clienteFormRoute(id: Int) = "clienteForm/$id"
}

private data class BottomDestination(
    val route: String,
    val labelRes: Int,
    val icon: ImageVector
)

private val bottomDestinations = listOf(
    BottomDestination(Screens.Dashboard, R.string.panel, Icons.Filled.Home),
    BottomDestination(Screens.Citas, R.string.citas, Icons.Filled.DateRange),
    BottomDestination(Screens.Clientes, R.string.clientes, Icons.Filled.People),
    BottomDestination(Screens.Servicios, R.string.servicios, Icons.Filled.Build),
    BottomDestination(Screens.Perfil, R.string.perfil, Icons.Filled.Person)
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = bottomDestinations.any { it.route == currentRoute }

    ServicioElectricistaTheme {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        bottomDestinations.forEach { destination ->
                            val label = stringResource(id = destination.labelRes)
                            NavigationBarItem(
                                selected = currentRoute == destination.route,
                                onClick = { navController.navigateToTab(destination.route) },
                                icon = {
                                    Icon(
                                        imageVector = destination.icon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screens.Login,
                modifier = Modifier.padding(innerPadding)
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

private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
