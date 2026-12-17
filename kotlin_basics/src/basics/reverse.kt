package basics

fun main() {
    val nums = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
    reverse(nums)
}

fun reverse(nums: List<Int>) {
    for (i in nums.size - 1 downTo 0) {
        println("${nums[i]} ")
    }
}