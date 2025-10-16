package com.example.suma.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable
fun inicioscreen(modifier: Modifier = Modifier) {
    var celsius by rememberSaveable { mutableStateOf("") }
    var resultado by rememberSaveable { mutableStateOf("") }
    class Conversor {
        fun celsiusAFahrenheit(c: Double): Double {
            return c * 9 / 5 + 32
        }
    }

    val conversor = Conversor()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.DarkGray)
            .padding(20.dp)
    ) {
        TextField(
            value = celsius,
            onValueChange = { celsius = it },
            label = { Text("Celsius") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            val c = celsius.toDoubleOrNull() ?: 0.0
            resultado = "${conversor.celsiusAFahrenheit(c)} °F"
        }) {
            Text("Convertir a Fahrenheit")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = resultado,
            fontSize = 40.sp,
            color = Color.White
        )
    }
}


@Preview (showBackground = true, showSystemUi = true)
@Composable
fun ver(){
    inicioscreen(modifier= Modifier.fillMaxSize())
}
