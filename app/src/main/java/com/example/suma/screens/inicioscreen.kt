package com.example.suma.screens

import android.R.attr.text
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.material3.TextButton
import androidx.compose.ui.unit.dp
@Composable
fun inicioscreen(modifier: Modifier = Modifier) {
    var valor by rememberSaveable { mutableStateOf("") }
    var ingreso by rememberSaveable { mutableStateOf("celsius") }
    var destino by rememberSaveable { mutableStateOf("farenheit") }
    var resultado by rememberSaveable { mutableStateOf("") }

    Column(modifier=modifier.padding(16.dp)){
        OutlinedTextField(
            value=valor,
            onValueChange = {valor=it},
            label={ Text("temperatura")}
        )
        Text("unidad principal: ")
        Row(horizontalArrangement= Arrangement.spacedBy(8.dp)){
            TextButton(onClick = {ingreso="celsius"}) {Text("celsius") }
            TextButton(onClick = {ingreso="farenheit"}) {Text("farenheit") }
            TextButton(onClick = {ingreso="kelvin"}) {Text("kelvin") }
        }
        Text("unidad final: ")
        Row(horizontalArrangement= Arrangement.spacedBy(8.dp)){
            TextButton(onClick = {destino="celsius"}) {Text("celsius") }
            TextButton(onClick = {destino="farenheit"}) {Text("farenheit") }
            TextButton(onClick = {destino="kelvin"}) {Text("kelvin") }
        }
        Button(onClick =  {
            val cantidad=valor.toDoubleOrNull()?:0.0
            resultado=when(ingreso to destino) {
                "celsius" to "farenheit" -> celsius(cantidad).afaren().cantidad.toString()
                "celsius" to "kelvin" -> celsius(cantidad).akelvin().cantidad.toString()
                "farenheit" to "celsius" -> farenheit(cantidad).acelsius().cantidad.toString()
                "farenheit" to "kelvin" -> farenheit(cantidad).akelvin().cantidad.toString()
                "kelvin" to "celsius" -> kelvin(cantidad).acelcius().cantidad.toString()
                "kelvin" to "farenheit" -> kelvin(cantidad).afaren().cantidad.toString()
                else -> cantidad.toString()
            }
        },
            modifier=Modifier.fillMaxWidth()
        ) {
        Text("convertir")
    }
        Spacer(modifier=Modifier.height(12.dp))
        Text( text="resultado: $resultado", modifier=Modifier.padding(top = 8.dp))
    }
}


@Preview (showBackground = true, showSystemUi = true)
@Composable
fun ver(){
    inicioscreen(modifier= Modifier.fillMaxSize())
}
