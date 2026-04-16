package com.bignerdranch.android.nabrodov_na_01_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton

class SecondActivity : AppCompatActivity() {
    private val units = arrayOf("Байт", "Килобайт", "Мегабайт", "Гигабайт")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val inputValue = findViewById<EditText>(R.id.inputNumber)
        val pickerFrom = findViewById<Spinner>(R.id.fromPicker)
        val pickerInto = findViewById<Spinner>(R.id.intoPicker)
        val btnConvert = findViewById<AppCompatButton>(R.id.calculateButton)
        val resultText = findViewById<TextView>(R.id.outputResult)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        pickerFrom.adapter = adapter
        pickerInto.adapter = adapter

        btnConvert.setOnClickListener {
            val text = inputValue.text.toString()
            if (text.isEmpty()) {
                resultText.text = "Ошибка, число не введено"
            }
            val number = text.toDouble()
            val fromUnit = pickerFrom.selectedItem.toString()
            val intoUnit = pickerInto.selectedItem.toString()
            val result = convert(number, fromUnit, intoUnit)
            resultText.text = "Результат: $result"
        }
    }

    private fun convert(number: Double, fromUnit: String, intoUnit: String): Double {
        val bytes = when (fromUnit) {
            "Байт" -> number
            "Килобайт" -> number * 1024
            "Мегабайт" -> number * 1024 * 1024
            "Гигабайт" -> number * 1024 * 1024 * 1024
            else -> number
        }

        return when (intoUnit) {
            "Байт" -> bytes
            "Килобайт" -> bytes / 1024
            "Мегабайт" -> bytes / 1024 / 1024
            "Гигабайт" -> bytes / 1024 / 1024 / 1024
            else -> bytes
        }
    }
}