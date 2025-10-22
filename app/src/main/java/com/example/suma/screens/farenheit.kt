package com.example.suma.screens

class farenheit(cantidad: Double):grados(cantidad){
    fun acelsius():celsius{
        var c=(cantidad-32)*5/9
        return celsius(c)
    }
    fun akelvin():kelvin{
        val c=(cantidad-32)*5/9
        val k=c+273.15
        return kelvin(k)
    }
}