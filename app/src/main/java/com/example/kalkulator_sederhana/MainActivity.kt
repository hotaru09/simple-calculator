package com.example.kalkulator_sederhana

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import com.example.kalkulator_sederhana.ui.theme.Calculator

class MainActivity : AppCompatActivity() {
    private lateinit var tvExpression: TextView
    private lateinit var tvResult: TextView
    private lateinit var calculator: Calculator
    private lateinit var btnEnglish: Button
    private lateinit var btnIndonesian: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        calculator = Calculator()
        initializeViews()
        setupNumberButtons()
        setupOperatorButtons()
        setupControlButtons()
        setupLanguageButtons()
        updateDisplay()
    }

    private fun initializeViews() {
        tvExpression = findViewById(R.id.tvExpression)
        tvResult = findViewById(R.id.tvResult)
        btnEnglish = findViewById(R.id.btnEnglish)
        btnIndonesian = findViewById(R.id.btnIndonesian)
    }

    private fun setupNumberButtons() {
        val numberButtons = listOf(
            R.id.btnZero, R.id.btnOne, R.id.btnTwo, R.id.btnThree, R.id.btnFour,
            R.id.btnFive, R.id.btnSix, R.id.btnSeven, R.id.btnEight, R.id.btnNine
        )

        numberButtons.forEach { buttonId ->
            findViewById<Button>(buttonId).setOnClickListener {
                val number = when (buttonId) {
                    R.id.btnZero -> "0"
                    R.id.btnOne -> "1"
                    R.id.btnTwo -> "2"
                    R.id.btnThree -> "3"
                    R.id.btnFour -> "4"
                    R.id.btnFive -> "5"
                    R.id.btnSix -> "6"
                    R.id.btnSeven -> "7"
                    R.id.btnEight -> "8"
                    R.id.btnNine -> "9"
                    else -> ""
                }
                calculator.appendNumber(number)
                updateDisplay()
            }
        }
    }

    private fun setupOperatorButtons() {
        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            calculator.setOperator("+")
            updateDisplay()
        }

        findViewById<Button>(R.id.btnSubtract).setOnClickListener {
            calculator.setOperator("-")
            updateDisplay()
        }

        findViewById<Button>(R.id.btnMultiply).setOnClickListener {
            calculator.setOperator("×")
            updateDisplay()
        }

        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            calculator.setOperator("÷")
            updateDisplay()
        }

        findViewById<Button>(R.id.btnPercentage).setOnClickListener {
            calculator.setOperator("%")
            updateDisplay()
        }

        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            val result = calculator.calculateResult()
            tvResult.text = result
            tvExpression.text = ""
        }

        findViewById<Button>(R.id.btnDecimal).setOnClickListener {
            calculator.appendDecimal()
            updateDisplay()
        }
    }

    private fun setupControlButtons() {
        findViewById<Button>(R.id.btnClear).setOnClickListener {
            calculator.clear()
            updateDisplay()
        }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            calculator.delete()
            updateDisplay()
        }
    }

    private fun setupLanguageButtons() {
        btnEnglish.setOnClickListener {
            setLocale("en")
            recreate()
        }

        btnIndonesian.setOnClickListener {
            setLocale("in")
            recreate()
        }
    }

    private fun setLocale(languageCode: String) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        val config = Configuration()
        config.setLocale(locale)
        baseContext.resources.updateConfiguration(config, baseContext.resources.displayMetrics)
    }

    private fun updateDisplay() {
        tvResult.text = calculator.getCurrentInput()
        tvExpression.text = calculator.getCurrentExpression()
    }
}