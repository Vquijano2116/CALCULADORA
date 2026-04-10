package com.utp.ioscalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.utp.ioscalculator.navigation.AppNavigation
import com.utp.ioscalculator.ui.theme.IOSCalculatorTheme

/**
 * MainActivity: Punto de entrada principal de la aplicación Android.
 * Hereda de ComponentActivity para usar Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Habilita el diseño de borde a borde (edge-to-edge) para que la UI use toda la pantalla.
        enableEdgeToEdge()
        
        // Establece el contenido de la actividad usando Jetpack Compose.
        setContent {
            // Aplica el tema personalizado de la calculadora iOS.
            IOSCalculatorTheme {
                // Llama al componente de navegación que gestiona las pantallas.
                AppNavigation()
            }
        }
    }
}
