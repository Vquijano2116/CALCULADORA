package com.utp.ioscalculator.history

/**
 * HistoryManager: Puente de compatibilidad para añadir operaciones al historial.
 * Llama al HistoryRepository para realizar la inserción real.
 */
object HistoryManager {
    fun addHistory(entry: String) {
        HistoryRepository.addOperation(entry)
    }
}
