package basics

fun main() {
    val scores = listOf(40, 55, 70, 58)
    assignGrade(scores)
}

fun assignGrade(scores: List<Int>) {
    var bestScore = scores[0]
    for (i in 1 until scores.size) {
        if (scores[i] > bestScore) {
            bestScore = scores[i]
        }
    }
    for (i in scores.indices) {
        if (scores[i] >= bestScore - 10) {
            println("Student $i score is ${scores[i]} and grade is A")
        } else if (scores[i] >= bestScore - 20) {
            println("Student $i score is ${scores[i]} and grade is B")
        } else if (scores[i] >= bestScore - 30) {
            println("Student $i score is ${scores[i]} and grade is C")
        } else if (scores[i] >= bestScore - 40) {
            println("Student $i score is ${scores[i]} and grade is D")
        } else {
            println("Student $i score is ${scores[i]} and grade is F")
        }
    }
}