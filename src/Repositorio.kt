/**
 * Repositorio en memoria que centraliza el almacenamiento de empleados y liquidaciones
 * mientras el programa está en ejecución.
 *
 * Al ser un singleton (`object`), garantiza una única fuente de datos compartida
 * entre todas las opciones del menú.
 */
object Repositorio {
    val listaEmpleados = mutableListOf<Empleado>()
    val listaLiquidaciones = mutableListOf<LiquidacionSueldo>()
}
