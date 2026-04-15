fun main() {
    val temp1 = 0.0
    val temp2 = 100.0
    var temp3 = -40.0

    printTemperature(temp1)
    printTemperature(temp2)
    printTemperature(temp3)
}

fun celsiusToFahrenheit(C: Double): Double {
    return C * 9 / 5 + 32
}

fun printTemperature(value: Double): Unit {
    println("$value°C = ${celsiusToFahrenheit(value)}°F")
}
