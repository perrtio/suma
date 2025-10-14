package com.example.suma.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.unit.sp
@Composable
fun inicioscreen(modifier: Modifier=Modifier){
    var numero1 by rememberSaveable{mutableStateOf("")}
    Column(
        modifier= modifier
            .fillMaxSize()
            .background(Color.DarkGray)
    ){
        TextField(
            value= numero1,
            onValueChange = { numero1= it}
        )
        Text(
            text = numero1,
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
