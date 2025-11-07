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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.suma.viewmodel.SumaViewModel

@Composable
fun inicioscreen(modifier: Modifier=Modifier, viewModel: SumaViewModel = viewModel()){

    Column(
        modifier= modifier
            .fillMaxSize()
            .background(Color.DarkGray)
            .padding(20.dp)
    ){
        TextField(
            value= viewModel.numero1.value,
            onValueChange = { viewModel.numero1.value= it},
            label= {Text("numero 1")}
        )
        Spacer(modifier=Modifier.height(10.dp))
        TextField(
            value=viewModel.numero2.value,
            onValueChange = {viewModel.numero2.value=it},
            label= {Text("numero2")}
        )
        Spacer(modifier=Modifier.height(10.dp))
        Button(onClick = {
            viewModel.calcular()
        }) {Text("Calcular")}
        Text(
            text = viewModel.resultado.value,
            fontSize = 40.sp,
            color=Color.White
        )

    }
}


@Preview (showBackground = true, showSystemUi = true)
@Composable
fun ver(){
    inicioscreen(modifier= Modifier.fillMaxSize())
}
