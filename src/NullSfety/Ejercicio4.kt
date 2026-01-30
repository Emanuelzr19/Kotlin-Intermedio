package NullSfety

fun validateStock(requested: Int?, available: Int?): Int {
    val validRequested = requested ?: return -1
    val validAvailable = available ?: return -1

    if (validRequested < 0) return -1
    if (validRequested > validAvailable) return -1

    return validRequested
}

fun main() {
    println(validateStock(5,10))
    // 5
    println(validateStock(null,10))
    // -1
    println(validateStock(-2,10))
    // -1
}
/*
null safety en Kotlin ayuda a evitar errores al trabajar con valores nulos.
Al principio requiere más cuidado al escribir el código, pero hace los programas
 más seguros y confiables.

 */