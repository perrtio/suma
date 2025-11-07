package com.example.suma.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class SumaViewModel : ViewModel() {
    var numero1 = mutableStateOf("")
    var numero2 = mutableStateOf("")
    var resultado = mutableStateOf("")

    fun calcular() {
        val n1 = numero1.value.toDoubleOrNull() ?: 0.0
        val n2 = numero2.value.toDoubleOrNull() ?: 0.0
        resultado.value = (n1 + n2).toString()
    }
}