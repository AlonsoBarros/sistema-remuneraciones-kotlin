/**
 * Representa la liquidación de sueldo de un [Empleado] para un periodo determinado,
 * incluyendo los haberes, los descuentos legales y el sueldo líquido final.
 */
data class LiquidacionSueldo(
    val empleado: Empleado,
    val periodo: String,
    val imponible: Double,
    val noImponible: Double,
    val descAfp: Double,
    val descSalud: Double,
    val descCesantia: Double,
    val totalDescuentos: Double,
    val sueldoLiquido: Double
) {
    /** Genera un resumen legible de la liquidación, listo para mostrar por consola. */
    fun resumen(): String {
        return """
            Liquidación de sueldo
            Periodo: $periodo
            Empleado: ${empleado.nombre} (${empleado.rut})
            Sueldo imponible: $imponible
            Haberes no imponibles: $noImponible
            Descuento AFP: $descAfp
            Descuento Salud: $descSalud
            Descuento Cesantía: $descCesantia
            --------------------------------
            Total Descuentos: $totalDescuentos
            Sueldo Líquido: $sueldoLiquido
        """.trimIndent()
    }

    companion object {
        // Tasas legales fijas usadas en el cálculo de descuentos.
        private const val TASA_SALUD = 0.07
        private const val TASA_CESANTIA = 0.006

        /**
         * Calcula la liquidación de sueldo de [empleado] para el [periodo] indicado,
         * aplicando los descuentos de AFP, salud y seguro de cesantía sobre el sueldo imponible.
         */
        fun calcular(periodo: String, empleado: Empleado): LiquidacionSueldo {
            val totalImponible = empleado.sueldoBase + empleado.bonosImponibles
            val totalNoImponible = empleado.bonosNoImponibles

            val descAfp = totalImponible * empleado.afp.tasa
            val descSalud = totalImponible * TASA_SALUD
            val descCesantia = totalImponible * TASA_CESANTIA

            val totalDescuentos = descAfp + descSalud + descCesantia
            val sueldoLiquido = totalImponible + totalNoImponible - totalDescuentos

            return LiquidacionSueldo(
                empleado = empleado,
                periodo = periodo,
                imponible = totalImponible,
                noImponible = totalNoImponible,
                descAfp = descAfp,
                descSalud = descSalud,
                descCesantia = descCesantia,
                totalDescuentos = totalDescuentos,
                sueldoLiquido = sueldoLiquido
            )
        }
    }
}
