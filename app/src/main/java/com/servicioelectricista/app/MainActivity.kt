package com.servicioelectricista.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.servicioelectricista.app.ui.navigation.AppNavigation
import com.servicioelectricista.app.ui.theme.ServicioElectricistaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                color = androidx.compose.material3.MaterialTheme.colorScheme.background
            ) {
                AppNavigation()
            }
        }
    }
}
