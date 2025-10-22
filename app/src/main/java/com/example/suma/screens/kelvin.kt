package com.example.suma.screens

class kelvin(cantidad:Double): grados(cantidad){

    fun acelcius():celsius{
        var c= cantidad - 273.15
        return celsius(c)
    }
    fun afaren():kelvin{
        var c=cantidad-273.15
        var f=c*9/5+32
        return kelvin(f)
    }
}