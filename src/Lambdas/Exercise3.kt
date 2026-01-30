package Lambdas

fun List<Int>.incremented(): List<Int> {
    val originalList = this
    return buildList {
        for (n in originalList) add(n + 1)
    }
}

fun main() {
    val originalList = listOf(1, 2, 3)
    val newList = originalList.incremented()
    println(newList)
    // [2, 3, 4]
}
/*
Las lambdas permiten trabajar directamente con un objeto dentro
 de una lambda, haciendo el código más limpio. Al principio pueden confundir, pero con
 práctica se entienden mejor.

 */