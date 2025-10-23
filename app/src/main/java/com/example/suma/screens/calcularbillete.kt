package com.example.suma.screens

class calcularbillete {
    val disponibles = listOf(
        billete(1000, "billete"),
        billete(500, "billete"),
        billete(200, "billete"),
        billete(100, "billete"),
        billete(50, "billete"),
        billete(20, "billete"),
        billete(10, "moneda"),
        billete(5, "moneda"),
        billete(2, "moneda"),
        billete(1, "moneda")
    )

    fun descomponer(monto: Int): List<cantidadbillete> {
        var restante = monto
        val resultado = mutableListOf<cantidadbillete>()

        for (b in disponibles) {
            val cuantos = if (restante >= b.valor) restante / b.valor else 0
            resultado.add(
                cantidadbillete(
                    billete = b,
                    cantidad = cuantos
                )
            )
            restante -= cuantos * b.valor
        }

        return resultado
    }
}