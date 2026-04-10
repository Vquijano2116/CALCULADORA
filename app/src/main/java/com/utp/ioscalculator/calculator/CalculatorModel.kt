package com.utp.ioscalculator.calculator

/**
 * CalculatorModel: Capa de datos y lógica matemática pura.
 * Proporciona operaciones matemáticas básicas para la calculadora.
 */
class CalculatorModel {

    /**
     * Suma dos números decimales.
     */
    fun add(num1: Double, num2: Double): Double {
        return num1 + num2
    }

    /**
     * Resta el segundo número al primero.
     */
    fun subtract(num1: Double, num2: Double): Double {
        return num1 - num2
    }

    /**
     * Multiplica dos números decimales.
     */
    fun multiply(num1: Double, num2: Double): Double {
        return num1 * num2
    }

    /**
     * Divide el primer número por el segundo.
     */
    fun divide(num1: Double, num2: Double): Double {
        return num1 / num2
    }
}
