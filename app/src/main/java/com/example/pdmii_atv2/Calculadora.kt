package com.example.calculator

class Calculadora {
    var num01: Double = 0.0
    var num02: Double = 0.0

    fun somar(): Double = num01 + num02
    fun subtrair(): Double = num01 - num02
    fun multiplicar(): Double = num01 * num02
    fun dividir(): Double {
        return if (num02 != 0.0) num01 / num02 else Double.NaN
    }
}