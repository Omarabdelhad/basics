package basics

fun main() {
    val nums = listOf(1, 0, 4, 3, 77, 8)
    val even = getEven(nums)
    println("The Even Numbers is $even")
}

fun getEven(nums: List<Int>): Int {
    var sum = 0
    for (i in nums.indices) {
        if (nums[i] % 2 == 0) {
            sum += nums[i]
        }
    }
    return sum
}