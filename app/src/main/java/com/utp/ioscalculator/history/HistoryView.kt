package com.utp.ioscalculator.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

/**
 * HistoryView: Componente que muestra el historial de operaciones realizadas.
 * Se presenta como una lista de elementos con fondo negro y tipografía blanca.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryView(
    navController: NavController,
    viewModel: HistoryViewModel = viewModel()
) {
    // Obtenemos la lista de operaciones desde el ViewModel.
    val operations = viewModel.operations

    // Scaffold: Estructura básica de la pantalla con una barra superior y un cuerpo.
    Scaffold(
        topBar = {
            // Barra superior personalizada con el título "Historial".
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Historial",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                // Botón de navegación para regresar a la calculadora.
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color(0xFFFFA70E)
                        )
                    }
                },
                // Botón de acción para limpiar el historial.
                actions = {
                    TextButton(onClick = { viewModel.clearHistory() }) {
                        Text("Borrar", color = Color(0xFFFFA70E))
                    }
                },
                // Colores de la barra superior al estilo iOS.
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black
                )
            )
        },
        containerColor = Color.Black
    ) { paddingValues ->
        // Si no hay operaciones guardadas, muestra un texto informativo centrado.
        if (operations.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay operaciones recientes",
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }
        } else {
            // LazyColumn: Lista eficiente que solo renderiza los elementos visibles.
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                // Iteramos la lista de operaciones en orden inverso (más reciente primero).
                items(operations.asReversed()) { operation ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.End
                    ) {
                        // Texto que muestra la operación con formato "4 - 4 = 0".
                        Text(
                            text = operation,
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Light
                        )
                        // Línea divisora entre elementos del historial.
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 8.dp),
                            thickness = 0.5.dp,
                            color = Color.DarkGray
                        )
                    }
                }
            }
        }
    }
}
