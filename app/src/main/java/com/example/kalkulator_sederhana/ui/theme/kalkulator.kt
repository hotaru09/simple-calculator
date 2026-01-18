package com.example.kalkulator_sederhana.ui.theme

import kotlin.math.pow

class Calculator {
    private var currentInput = "0"
    private var currentExpression = ""
    private var lastOperator = ""
    private var lastNumber = ""
    private var isNewCalculation = true

    fun appendNumber(number: String) {
        if (isNewCalculation) {
            currentInput = number
            isNewCalculation = false
        } else {
            if (currentInput == "0") {
                currentInput = number
            } else {
                currentInput += number
            }
        }
        lastNumber = currentInput
    }

    fun appendDecimal() {
        if (isNewCalculation) {
            currentInput = "0."
            isNewCalculation = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        lastNumber = currentInput
    }

    fun setOperator(operator: String) {
        if (currentExpression.isNotEmpty() && !isNewCalculation) {
            // Hitung dulu jika ada operasi sebelumnya
            calculateResult()
        }

        currentExpression = if (currentInput.isNotEmpty()) {
            "$currentInput $operator "
        } else {
            "$lastNumber $operator "
        }

        lastOperator = operator
        currentInput = ""
    }

    fun calculateResult(): String {
        if (currentExpression.isNotEmpty() && currentInput.isNotEmpty()) {
            val expression = "$currentExpression$currentInput"
            try {
                val result = evaluateExpression(expression)
                currentInput = result.toString()
                currentExpression = ""
                isNewCalculation = true
                return formatResult(result)
            } catch (e: Exception) {
                return "Error"
            }
        }
        return currentInput
    }

    private fun evaluateExpression(expression: String): Double {
        val parts = expression.split(" ")
        if (parts.size != 3) return currentInput.toDoubleOrNull() ?: 0.0

        val num1 = parts[0].toDouble()
        val operator = parts[1]
        val num2 = parts[2].toDouble()

        return when (operator) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "×" -> num1 * num2
            "÷" -> if (num2 != 0.0) num1 / num2 else throw ArithmeticException("Division by zero")
            "%" -> num1 % num2
            else -> throw IllegalArgumentException("Unknown operator")
        }
    }

    private fun formatResult(value: Double): String {
        return if (value % 1 == 0.0) {
            value.toInt().toString()
        } else {
            String.format("%.8f", value).trimEnd('0').trimEnd('.')
        }
    }

    fun clear() {
        currentInput = "0"
        currentExpression = ""
        lastOperator = ""
        lastNumber = ""
        isNewCalculation = true
    }

    fun delete() {
        if (currentInput.isNotEmpty() && currentInput != "0") {
            currentInput = currentInput.dropLast(1)
            if (currentInput.isEmpty()) {
                currentInput = "0"
                isNewCalculation = true
            }
        }
    }

    fun getCurrentInput(): String = currentInput
    fun getCurrentExpression(): String = currentExpression
    fun setCurrentInput(value: String) {
        currentInput = value
    }
}