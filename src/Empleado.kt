/**
 * Representa a un trabajador de la empresa junto con la información necesaria
 * para calcular su liquidación de sueldo.
 *
 * @property rut RUT del empleado, utilizado como identificador único dentro del sistema.
 * @property sueldoBase Sueldo base mensual, antes de bonos y descuentos.
 * @property bonosImponibles Bonos que sí tributan y forman parte del sueldo imponible (ej: bono de responsabilidad).
 * @property bonosNoImponibles Bonos que no tributan (ej: colación, movilización).
 */
data class Empleado(
    val rut: String,
    val nombre: String,
    val sueldoBase: Double,
    val direccion: Direccion,
    val afp: AFP,
    val bonosImponibles: Double,
    val bonosNoImponibles: Double
) {
    override fun toString(): String {
        return "RUT: $rut, Nombre: $nombre, Sueldo Base: $$sueldoBase, AFP: ${afp.nombre}"
    }
}
