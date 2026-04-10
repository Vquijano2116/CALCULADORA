package com.utp.ioscalculator.calculator

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.utp.ioscalculator.history.HistoryManager

/**
 * CalculatorViewModel: Gestiona el estado de la calculadora y la lógica de interacción.
 * Actúa como intermediario entre la vista (CalculatorView) y el modelo (CalculatorModel).
 */
class CalculatorViewModel: ViewModel() {

    // Instancia del modelo para realizar cálculos.
    private val model = CalculatorModel()
    
    // Estado que contiene el texto principal que se muestra en pantalla (números y operadores).
    val result = mutableStateOf("0")
    
    // Estado que guarda la expresión completa después de calcular (ej. "4 - 4 = 0").
    val expression = mutableStateOf("")
    
    // Lista mutable que almacena los componentes de la operación actual (números y operadores por separado).
    var contentResult = mutableListOf("0")
    
    // Bandera para saber si el resultado actual es producto de un cálculo finalizado.
    private var isCalculated = false

    /**
     * Actualiza el valor de 'result' uniendo todos los elementos de 'contentResult'.
     * Esto permite mostrar "1 + 1" en tiempo real.
     */
    fun showContent() {
        if (contentResult.isEmpty()) {
            result.value = "0"
            return
        }
        // Une los elementos con espacios y reemplaza puntos por comas para el formato visual.
        result.value = contentResult.joinToString(" ").replace(".", ",")
    }

    /**
     * Verifica si un string es uno de los operadores básicos.
     */
    private fun isOperator(s: String): Boolean = s == "÷" || s == "x" || s == "-" || s == "+" || s == "%"

    /**
     * Función principal que procesa el clic de cualquier botón de la calculadora.
     */
    fun manageClickButtons(valueButton: String) {
        if (valueButton.isEmpty()) return

        when (valueButton) {
            "AC" -> { // Reinicia todo
                contentResult.clear()
                contentResult.add("0")
                expression.value = ""
                isCalculated = false
            }
            "⁺/₋" -> { // Cambia el signo del último número ingresado
                val lastIndex = contentResult.size - 1
                if (lastIndex >= 0) {
                    val last = contentResult[lastIndex]
                    if (!isOperator(last)) {
                        val currentVal = last.toDoubleOrNull() ?: 0.0
                        if (currentVal != 0.0) {
                            val toggled = if (last.startsWith("-")) last.substring(1) else "-$last"
                            contentResult[lastIndex] = toggled
                        }
                    }
                }
                isCalculated = false
            }
            "%","÷", "x", "-", "+" -> { // Gestión de operadores
                if (isCalculated) {
                    // Si ya se calculó, usa el resultado como base para la nueva operación.
                    val currentResult = result.value.replace(",", ".")
                    contentResult.clear()
                    contentResult.add(currentResult)
                    isCalculated = false
                }
                val last = contentResult.lastOrNull()
                if (last != null) {
                    if (isOperator(last)) {
                        // Reemplaza el operador si ya había uno al final.
                        contentResult[contentResult.size - 1] = valueButton
                    } else {
                        // Añade el nuevo operador.
                        contentResult.add(valueButton)
                    }
                }
            }
            "=" -> { // Ejecuta el cálculo final
                calculateResult()
            }
            "," -> { // Gestión de decimales
                if (isCalculated) {
                    contentResult.clear()
                    contentResult.add("0.")
                    isCalculated = false
                } else {
                    val lastIndex = contentResult.size - 1
                    if (lastIndex >= 0) {
                        val last = contentResult[lastIndex]
                        if (!isOperator(last)) {
                            if (!last.contains(".")) {
                                contentResult[lastIndex] = "$last."
                            }
                        } else {
                            contentResult.add("0.")
                        }
                    } else {
                        contentResult.add("0.")
                    }
                }
            }
            else -> { // Gestión de dígitos (0-9)
                if (isCalculated) {
                    // Si se acaba de calcular, borra y empieza un número nuevo.
                    contentResult.clear()
                    contentResult.add(valueButton)
                    isCalculated = false
                } else {
                    val lastIndex = contentResult.size - 1
                    if (lastIndex < 0 || isOperator(contentResult[lastIndex])) {
                        // Si no hay nada o el último era operador, añade el dígito como nuevo elemento.
                        contentResult.add(valueButton)
                    } else {
                        // Si el último era un número, concatena el dígito.
                        val last = contentResult[lastIndex]
                        if (last == "0") {
                            contentResult[lastIndex] = valueButton
                        } else {
                            contentResult[lastIndex] = last + valueButton
                        }
                    }
                }
            }
        }
        showContent() // Refresca la UI
    }

    /**
     * Realiza el cálculo matemático de la expresión almacenada en 'contentResult'.
     */
    fun calculateResult() {
        if (contentResult.size < 3) return
        
        val fullExpression = contentResult.joinToString(" ")
        
        var finalValue = 0.0
        try {
            var i = 0
            if (contentResult.isNotEmpty()) {
                finalValue = contentResult[0].toDoubleOrNull() ?: 0.0
                i = 1
                // Itera sobre la lista procesando pares de (operador, número).
                while (i < contentResult.size - 1) {
                    val op = contentResult[i]
                    val nextVal = contentResult[i+1].toDoubleOrNull() ?: 0.0
                    
                    finalValue = when (op) {
                        "+" -> model.add(finalValue, nextVal)
                        "-" -> model.subtract(finalValue, nextVal)
                        "x" -> model.multiply(finalValue, nextVal)
                        "÷" -> if (nextVal != 0.0) model.divide(finalValue, nextVal) else Double.NaN
                        "%" -> finalValue % nextVal
                        else -> finalValue
                    }
                    i += 2
                }
            }
            
            // Formatea el resultado para quitar decimales innecesarios (ej. 4.0 -> 4).
            val resultString = if (finalValue.isNaN()) {
                "Error"
            } else {
                if (finalValue % 1.0 == 0.0) {
                    finalValue.toLong().toString()
                } else {
                    finalValue.toString()
                }
            }
            
            // Crea la entrada para el historial y la guarda.
            val historyEntry = "$fullExpression = $resultString".replace(".", ",")
            expression.value = historyEntry
            result.value = resultString.replace(".", ",")
            
            // Envía la operación al gestor de historial.
            HistoryManager.addHistory(historyEntry)
            
            // Prepara la lista para continuar operando sobre el resultado.
            contentResult.clear()
            contentResult.add(resultString)
            isCalculated = true
            
        } catch (e: Exception) {
            result.value = "Error"
            isCalculated = true
        }
    }
}
