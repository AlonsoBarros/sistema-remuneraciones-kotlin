/**
 * Dirección física asociada a un [Empleado].
 */
data class Direccion(
    val calle: String,
    val numero: Int,
    val ciudad: String,
    val region: String
) {
    override fun toString(): String = "$calle $numero, $ciudad, $region"
}
