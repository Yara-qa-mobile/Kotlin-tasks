fun main () {
    println("FOR:")
    printWithFor(3)
    println("WHILE:")
    printWithWhile(3)
    println("REPEAT:")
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