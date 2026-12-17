package basics

fun main() {
    val numbers = listOf(1, 2, 3, 1, 3, 6)
    countGeneral(numbers)
}

fun countGeneral(numbers: List<Int>) {
    for (i in numbers.indices) {
        var found = false

        for (j in 0 until i) {
            if (numbers[i] == numbers[j]) {
                found = true
                break
            }
        }

        if (!found) {
            var count = 0

            for (k in numbers.indices) {
                if (numbers[i] == numbers[k]) {
                    count++
                }
            }

            println("${numbers[i]} -> $count")
        }
    }
}