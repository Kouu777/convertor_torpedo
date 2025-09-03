package com.example.practicaprueba.usdpesos

object Convertor {
    //Fun Convertir clp a usd

    fun conv_usd_d(valorPeso: Int): Double{
        var tipoCambio: Double = 900.0
        var resultado: Double = valorPeso/tipoCambio
        return resultado
    }

    fun conv_usd_s(valorPeso: Int): String{
        try {
            var tipoCambio: Double = 900.0
            var resultado: Double = valorPeso / tipoCambio
            return resultado.toString()
        }catch (e: ArithmeticException){
            return "0"
        }finally {
            println("error: division en cero")
        }
    }

    fun conv_usd_int(valorPeso: Int): Int{
        var tipoCambio: Int = 900
        var resultado:Int = valorPeso / tipoCambio
        return resultado
    }
}