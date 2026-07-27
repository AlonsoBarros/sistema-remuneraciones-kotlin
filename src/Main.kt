/**
 * Sistema de gestión de remuneraciones para una empresa.
 *
 * Permite administrar una nómina de empleados y generar sus liquidaciones de sueldo,
 * aplicando los descuentos legales correspondientes (AFP, salud y seguro de cesantía).
 */
class SistemaRemuneraciones {

    private val empleados = Repositorio.listaEmpleados
    private val liquidaciones = Repositorio.listaLiquidaciones

    /** Inicia el ciclo principal del programa, mostrando el menú hasta que el usuario decida salir. */
    fun iniciar() {
        var opcion: Int
        do {
            mostrarMenu()
            opcion = readLine()?.toIntOrNull() ?: -1

            when (opcion) {
                0 -> println("¡Hasta luego!")
                1 -> listarEmpleados()
                2 -> agregarEmpleado()
                3 -> generarLiquidacionPorRut()
                4 -> listarLiquidaciones()
                5 -> filtrarEmpleadosPorAfp()
                6 -> eliminarEmpleado()
                else -> println("Opción no encontrada.")
            }
        } while (opcion != 0)
    }

    private fun mostrarMenu() {
        println("\n*** MENÚ ***")
        println("1. Listar empleados")
        println("2. Agregar empleado")
        println("3. Generar liquidación por RUT")
        println("4. Listar liquidaciones")
        println("5. Filtrar empleados por AFP")
        println("6. Eliminar empleado")
        println("0. Salir")
        print("Ingrese una opción: ")
    }

    private fun listarEmpleados() {
        println("**** LISTA DE EMPLEADOS ****")
        if (empleados.isEmpty()) {
            println("No hay empleados registrados. Agregue uno primero.")
        } else {
            empleados.forEach { empleado -> println(empleado) }
        }
    }

    private fun agregarEmpleado() {
        println("*** AGREGAR EMPLEADO ***")
        print("Ingrese el nombre completo: ")
        val nombre = readLine().orEmpty()
        print("Ingrese el RUT: ")
        val rut = readLine().orEmpty()
        print("Ingrese el sueldo base: ")
        val sueldoBase = readLine()?.toDoubleOrNull() ?: 0.0

        println("*** Datos de dirección ***")
        print("Calle: ")
        val calle = readLine().orEmpty()
        print("Número: ")
        val numero = readLine()?.toIntOrNull() ?: 0
        print("Ciudad: ")
        val ciudad = readLine().orEmpty()
        print("Región: ")
        val region = readLine().orEmpty()
        val direccion = Direccion(calle, numero, ciudad, region)

        println("*** Datos de la AFP ***")
        print("Nombre de la AFP: ")
        val nombreAfp = readLine().orEmpty()
        print("Tasa de descuento de AFP (ej: 0.114): ")
        val tasaAfp = readLine()?.toDoubleOrNull() ?: 0.0
        val afp = AFP(nombreAfp, tasaAfp)

        print("Ingrese bonos imponibles: ")
        val bonosImponibles = readLine()?.toDoubleOrNull() ?: 0.0
        print("Ingrese bonos no imponibles: ")
        val bonosNoImponibles = readLine()?.toDoubleOrNull() ?: 0.0

        val nuevoEmpleado = Empleado(
            rut = rut,
            nombre = nombre,
            sueldoBase = sueldoBase,
            direccion = direccion,
            afp = afp,
            bonosImponibles = bonosImponibles,
            bonosNoImponibles = bonosNoImponibles
        )
        empleados.add(nuevoEmpleado)
        println("Empleado agregado exitosamente.")
    }

    private fun generarLiquidacionPorRut() {
        println("*** Generar liquidación por RUT ***")
        print("Ingrese el RUT del empleado: ")
        val rut = readLine().orEmpty()

        val empleado = empleados.find { it.rut == rut }
        if (empleado == null) {
            println("Error: no se encontró el empleado con el RUT proporcionado.")
            return
        }

        print("Ingrese el periodo de la liquidación: ")
        val periodo = readLine().orEmpty()

        val liquidacion = LiquidacionSueldo.calcular(periodo, empleado)
        liquidaciones.add(liquidacion)
        println("Liquidación generada y guardada exitosamente.")
        println(liquidacion.resumen())
    }

    private fun listarLiquidaciones() {
        println("*** Lista de liquidaciones ***")
        if (liquidaciones.isEmpty()) {
            println("No hay liquidaciones generadas.")
        } else {
            liquidaciones.forEach {
                println(it.resumen())
                println("---------------------------------")
            }
        }
    }

    private fun filtrarEmpleadosPorAfp() {
        println("*** Filtrar empleados por AFP ***")
        print("Ingrese el nombre de la AFP a filtrar: ")
        val nombreAfp = readLine().orEmpty()
        val empleadosFiltrados = empleados.filter { it.afp.nombre.equals(nombreAfp, ignoreCase = true) }

        if (empleadosFiltrados.isEmpty()) {
            println("No se encontraron empleados para esa AFP.")
        } else {
            empleadosFiltrados.forEach { println(it) }
        }
    }

    private fun eliminarEmpleado() {
        println("*** Eliminar empleado por RUT ***")
        print("Ingrese el RUT del empleado a eliminar: ")
        val rut = readLine().orEmpty()
        val empleado = empleados.find { it.rut == rut }

        if (empleado != null) {
            empleados.remove(empleado)
            println("Empleado eliminado correctamente.")
        } else {
            println("No se encontró un empleado con ese RUT.")
        }
    }
}

/** Punto de entrada del programa. */
fun main() {
    SistemaRemuneraciones().iniciar()
}
