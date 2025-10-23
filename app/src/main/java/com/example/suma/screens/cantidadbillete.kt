package com.example.suma.screens

class cantidadbillete(val billete: billete, val cantidad: Int){
    fun uso():Int{
        return if (cantidad>0) 1 else 0
    }
}