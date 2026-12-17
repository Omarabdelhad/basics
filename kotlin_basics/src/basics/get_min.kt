package basics
fun main() {
    val numbers = listOf(8, 0, 1, 5)
    val min = getMin(numbers)
    println(min) // 0
}

fun getMin(numbers: List<Int>): Int {
    var n = numbers[0]
    for (item in numbers) {
        if (item < n) n = item
    }
    return n
}