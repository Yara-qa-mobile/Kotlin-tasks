fun main () {
    println("printWithFor(3):")
    printWithFor(3)
    println("printWithWhile(3):")
    printWithWhile(3)
    println("printWithRepeat(3):")
    printWithRepeat(3)
}

fun printWithFor(n: Int) {
    for (i in 1..10) {
        println("$n x $i = ${n*i}")
    }
}

fun printWithWhile(n: Int) {
    var multiplier: Int = 0
    while (multiplier <= 9) {
        multiplier++
        println("$n x $multiplier = ${n*multiplier}")
    }
}

fun printWithRepeat(n: Int) {
    repeat(10) {
        i -> val multiplier = i + 1
        println("$n x $multiplier = ${n*multiplier}")
    }
}