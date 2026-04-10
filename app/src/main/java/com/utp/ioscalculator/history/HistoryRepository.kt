package com.utp.ioscalculator.history

import androidx.compose.runtime.mutableStateListOf

/**
 * HistoryRepository: Objeto global (Singleton) que almacena el historial de operaciones.
 * Al ser un 'object', los datos persisten mientras la aplicación esté abierta,
 * permitiendo compartir el historial entre la calculadora y la vista de historial.
 */
object HistoryRepository {
    
    // Lista reactiva que contiene las cadenas de texto de las operaciones (ej. "4 - 4 = 0").
    val operationsList = mutableStateListOf<String>()

    /**
     * Añade una nueva operación al inicio de la lista para que aparezca primero en la vista.
     */
    fun addOperation(operation: String) {
        operationsList.add(0, operation)
    }
}
