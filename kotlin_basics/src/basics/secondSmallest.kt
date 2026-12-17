package basics

fun main() {
    val numbers = listOf(1, 3, 5, 7, 0, 2)
    val second = getSecondSmallest(numbers)
    println(second)
}

fun getSecondSmallest(numbers: List<Int>): Int {
    var smallest = numbers[0]
    var secondSmallest = numbers[1]
    if (secondSmallest < smallest) {
        val temp = smallest
        smallest = secondSmallest
        secondSmallest = temp
    }
    for (i in 2 until numbers.size) {
        if (numbers[i] < smallest) {
            secondSmallest = smallest
            smallest = numbers[i]
        } else if (numbers[i] < secondSmallest && numbers[i] != smallest) {
            secondSmallest = numbers[i]
        }
    }
    return secondSmallest
}