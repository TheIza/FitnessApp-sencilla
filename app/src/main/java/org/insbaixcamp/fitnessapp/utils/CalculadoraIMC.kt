package org.insbaixcamp.fitnessapp.utils

import kotlin.math.round

class CalculadoraIMC {

    companion object {

        fun calcularIMC(pes: Double, alçada: Int): Double {
            if (alçada <= 0 || pes < 0 || !pes.isFinite()) return 0.0
            val alturaMetres = alçada.toDouble() / 100

            val imc = pes / (alturaMetres * alturaMetres)

            return round(imc * 100) / 100.0
        }
    }
}