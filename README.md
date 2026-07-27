# Sistema de Remuneraciones y AFP en Kotlin

Aplicación de consola desarrollada en **Kotlin** que simula el proceso de liquidación de sueldos de una empresa: registro de empleados, cálculo de descuentos previsionales (AFP, salud y cesantía) y generación de liquidaciones de sueldo.

## Descripción del problema

Toda empresa necesita administrar a sus trabajadores y calcular mensualmente cuánto deben recibir de forma líquida, una vez aplicados los descuentos legales chilenos (AFP, salud y seguro de cesantía). Este proyecto resuelve ese flujo de RR.HH. a nivel básico, permitiendo:

- Registrar empleados con su información personal, dirección y AFP asociada.
- Calcular automáticamente la liquidación de sueldo de un empleado según su sueldo base, bonos y tasas de descuento.
- Consultar, filtrar y eliminar empleados de la nómina.
- Mantener un historial de todas las liquidaciones generadas durante la ejecución.

## Conceptos técnicos demostrados

- **Programación Orientada a Objetos (POO)**: separación de responsabilidades en clases con un propósito único (`Empleado`, `AFP`, `Direccion`, `LiquidacionSueldo`, `Repositorio`, `SistemaRemuneraciones`).
- **Encapsulamiento**: la lógica del menú y las operaciones sobre la nómina viven dentro de `SistemaRemuneraciones`, en lugar de funciones sueltas y variables globales.
- **Data classes**: uso de `data class` para modelar entidades, aprovechando `equals()`, `hashCode()`, `copy()` y `toString()` generados automáticamente.
- **Object / Singleton**: `Repositorio` centraliza el almacenamiento en memoria como única fuente de verdad durante la ejecución del programa.
- **Funciones de extensión de colecciones (Kotlin idiomático)**: uso de `find`, `filter`, `forEach` sobre listas mutables.
- **Null-safety**: manejo de entradas del usuario con `?:`, `orEmpty()` y `toIntOrNull()` / `toDoubleOrNull()` para evitar excepciones por datos inválidos.
- **Constantes con nombre**: las tasas legales de salud y cesantía están declaradas como constantes (`TASA_SALUD`, `TASA_CESANTIA`) en vez de "números mágicos" sueltos en el código.

## Tecnologías utilizadas

- **Lenguaje:** Kotlin
- **Paradigma:** Programación Orientada a Objetos
- **Entorno recomendado:** IntelliJ IDEA (Community Edition) o cualquier IDE con soporte para Kotlin
- **Ejecución:** Aplicación de consola (sin dependencias externas)

## Cómo ejecutar el proyecto

### Opción 1: Con IntelliJ IDEA
1. Clona este repositorio: `git clone <url-del-repositorio>`
2. Abre la carpeta del proyecto en IntelliJ IDEA.
3. Espera a que el IDE indexe los archivos `.kt` dentro de `src/`.
4. Ejecuta la función `main()` ubicada en `Main.kt` (botón verde junto a la función).

### Opción 2: Desde la línea de comandos (con Kotlin instalado)
```bash
# Compilar todos los archivos fuente
kotlinc src/*.kt -include-runtime -d sistema-remuneraciones.jar

# Ejecutar el programa
java -jar sistema-remuneraciones.jar
```

## Funcionalidades del menú

```
1. Listar empleados
2. Agregar empleado
3. Generar liquidación por RUT
4. Listar liquidaciones
5. Filtrar empleados por AFP
6. Eliminar empleado
0. Salir
```

## Estructura del proyecto

```
sistema-remuneraciones-kotlin/
├── src/
│   ├── Main.kt              # Punto de entrada y lógica del menú (SistemaRemuneraciones)
│   ├── Empleado.kt          # Modelo de datos: empleado
│   ├── AFP.kt                # Modelo de datos: AFP
│   ├── Direccion.kt          # Modelo de datos: dirección
│   ├── LiquidacionSueldo.kt  # Modelo + lógica de cálculo de liquidación
│   └── Repositorio.kt        # Almacenamiento en memoria (singleton)
└── README.md
```

## Posibles mejoras futuras

- Persistencia de datos en archivo (CSV / JSON) o base de datos.
- Validación de formato de RUT (dígito verificador).
- Exportación de liquidaciones a PDF.
- Interfaz gráfica (Compose Multiplatform o Swing).

---

Proyecto desarrollado como parte de la formación en Ingeniería Civil Informática.
