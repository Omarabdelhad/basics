package basics

fun main() {
    val numbers = listOf(1, 2, 3, 2, 4, 1, 5, 3, 6)
    getDistinctNumbers(numbers)
}

fun getDistinctNumbers(numbers: List<Int>) {
    var count = 0

    for (i in numbers.indices) {
        var found = false

        for (j in 0 until i) {
            if (numbers[i] == numbers[j]) {
                found = true
                break
            }
        }

        if (!found) {
            count++
        }
    }

    println("Number of distinct numbers: $count")

    for (i in numbers.indices) {
        var found = false

        for (j in 0 until i) {
            if (numbers[i] == numbers[j]) {
                found = true
                break
            }
        }

        if (!found) {
            println("${numbers[i]} ")
        }
    }
}