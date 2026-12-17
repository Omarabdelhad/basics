package basics

fun main() {
    val numbers = listOf(2, 4, 3, 6, 0)
    average(numbers)
}

fun average(numbers: List<Int>) {
    var above = 0
    var below = 0
    var equal = 0
    var sum = 0

    for (i in numbers.indices) {
        sum += numbers[i]
    }
    val mid: Double = sum.toDouble() / numbers.size

    for (j in numbers.indices) {
        if (numbers[j] > mid) {
            above++
        } else if (numbers[j].toDouble() == mid) {
            equal++
        } else {
            below++
        }
    }

    println("Average: $mid")
    println("Scores above to average: $above")
    println("Scores equal to average: $equal")
    println("Scores below average: $below")
}