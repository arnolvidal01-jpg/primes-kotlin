fun main() {
    val numeros = listOf(1, 2, 4, 7, 13, 9, 23)
    for (n in numeros) {
        println("$n -> ${esPrimo(n)}")
    }
}

fun esPrimo(numero: Int): Boolean {
    if (numero < 2) return false
    for (i in 2..Math.sqrt(numero.toDouble()).toInt()) {
        if (numero % i == 0) return false
    }
    return true
}
