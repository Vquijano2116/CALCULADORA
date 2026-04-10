package com.utp.ioscalculator.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.utp.ioscalculator.history.HistoryView
import com.utp.ioscalculator.calculator.ShowCalculator

/**
 * AppNavigation: Gestiona el enrutamiento de la aplicación.
 * Define qué pantalla mostrar según la ruta activa.
 */
@Composable
fun AppNavigation() {

    // navController: El controlador encargado de realizar los saltos entre pantallas.
    val navController = rememberNavController()

    // NavHost: Define el grafo de navegación y la pantalla de inicio ("calculator").
    NavHost(
        navController = navController,
        startDestination = "calculator"
    ) {

        // Definición de la ruta para la calculadora.
        composable("calculator") {
            // Pasamos el navController para que la calculadora pueda navegar al historial.
            ShowCalculator(navController = navController)
        }

        // Definición de la ruta para el historial.
        composable("history") {
            // Pasamos el navController para que el historial pueda regresar a la calculadora.
            HistoryView(navController = navController)
        }
    }
}
