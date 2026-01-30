package LibreriasYApis

import kotlin.time.measureTime

fun main() {
    val timeTaken = measureTime {
        // Simulate some data processing
        val data = List(1000) { it * 2 }
        val filteredData = data.filter { it % 3 == 0 }

        // Simulate processing the filtered data
        val processedData = filteredData.map { it / 2 }
        println("Processed data")
    }

    println("Time taken: $timeTaken") // e.g. 16 ms
}
/*
Las librerías y APIs en Kotlin permiten reutilizar código ya hecho para ahorrar tiempo.
Son útiles porque facilitan crear programas más completos sin tener que empezar desde cero.

 */