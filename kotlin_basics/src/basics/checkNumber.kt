package basics

fun main() {
    val nums = listOf(3, 0, 1, 4, 2, 8)
    val check1 = check(nums, 7)
    println(check1)
}

fun check(nums: List<Int>, n: Int): Boolean {
    for (i in nums.indices) {
        if (nums[i] == n) {
            return true
        }
    }
    return false
}