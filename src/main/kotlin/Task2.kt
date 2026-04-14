fun main () {
    println(getGrade(95))
    println(getGrade(82))
    println(getGrade(null))
    println(getGrade(45))
}

fun getGrade(score: Int?): String {
    val value = score ?: return "Немає даних"

    return when (value) {
        in 90..100 -> "A"
        in 75..89 -> "B"
        in 60..74 -> "C"
        in 0..59 -> "F"
        else -> "Invalid value"
    }
}