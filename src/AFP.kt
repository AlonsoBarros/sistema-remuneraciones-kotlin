/**
 * Representa una Administradora de Fondos de Pensiones (AFP).
 *
 * @property nombre Nombre comercial de la AFP (ej: "Habitat", "Capital").
 * @property tasa Tasa de descuento previsional aplicada sobre el sueldo imponible (ej: 0.114 = 11.4%).
 */
data class AFP(
    val nombre: String,
    val tasa: Double
) {
    override fun toString(): String = "$nombre - Tasa: $tasa"
}
