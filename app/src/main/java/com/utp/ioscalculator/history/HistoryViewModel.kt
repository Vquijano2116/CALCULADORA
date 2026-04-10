package com.utp.ioscalculator.history

import androidx.lifecycle.ViewModel

/**
 * HistoryViewModel: Proporciona los datos del historial a la vista.
 * Se comunica con el HistoryRepository para obtener la lista de operaciones.
 */
class HistoryViewModel : ViewModel() {
    
    // Lista de operaciones expuesta para ser observada por el componente HistoryView.
    val operations = HistoryRepository.operationsList

    /**
     * Limpia todas las operaciones guardadas en el historial.
     */
    fun clearHistory() {
        HistoryRepository.operationsList.clear()
    }
}
