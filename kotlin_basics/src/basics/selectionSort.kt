package basics

fun main() {
    val numbers = mutableListOf(64, 25, 12, 22, 11)

    selectionSort(numbers)
    println(" $numbers")
}

fun selectionSort(arr: MutableList<Int>) {
    val n = arr.size

    for (i in 0 until n - 1) {
        var minIndex = i

        for (j in i + 1 until n) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j
            }
        }

        if (minIndex != i) {
            val temp = arr[i]
            arr[i] = arr[minIndex]
            arr[minIndex] = temp
        }
    }
}