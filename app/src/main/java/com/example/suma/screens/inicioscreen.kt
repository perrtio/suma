package com.example.suma.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
@Composable
fun inicioscreen(modifier: Modifier = Modifier) {
    var entrada by rememberSaveable { mutableStateOf("") }
    var resultadoLista by rememberSaveable { mutableStateOf(listOf<cantidadbillete>()) }
    val calculadora = remember { calcularbillete() }
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        OutlinedTextField(
            value = entrada,
            onValueChange = { entrada = it },
            label = { Text("Cantidad de dinero") }
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = {
                val monto = entrada.toIntOrNull() ?: 0
                resultadoLista = calculadora.descomponer(monto)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular billetes")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Resultado:",
            fontWeight = FontWeight.Bold
        )
        Column(modifier = Modifier.padding(top = 8.dp)) {
            resultadoLista.forEach { item -> Text(text = "${item.billete.tipo} ${item.billete.valor} -> cantidad: ${item.cantidad}  usa:${item.uso()}"
                )
            }
        }
    }
}


@Preview (showBackground = true, showSystemUi = true)
@Composable
fun ver(){
    inicioscreen(modifier= Modifier.fillMaxSize())
}
