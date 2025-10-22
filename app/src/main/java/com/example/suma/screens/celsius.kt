package com.example.suma.screens

class celsius(cantidad:Double):grados(cantidad){
    fun afaren():farenheit{
        var f=cantidad*9/5+35
        return farenheit(f)
    }
    fun akelvin():kelvin{
        var k=cantidad+273.15
        return kelvin(k)
    }
}