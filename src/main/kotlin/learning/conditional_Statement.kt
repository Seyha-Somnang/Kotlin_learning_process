package learning

typealias score = Float

fun main() {
    val score: score = 90f
//    getStudentScore(score)
    getStudentScoreWhen(score)
}

fun getStudentScore (score: score) {
    var grade = ""

    if (score in 90.00 .. 100.00) grade = "A"
    else if (score in 80.00 .. 89.00) grade = "B"
    else if (score in 70.00 .. 79.00) grade = "C"
    else if (score in 60.00 .. 69.00) grade = "D"
    else if (score in 50.00 .. 59.00) grade = "E"
    else if (score in 0.00 .. 49.00) grade = "F"
    else println("Invalid Score.")

    println("You got $score in your exam, with $grade grade.")
}

fun getStudentScoreWhen (score: score) {
    val grade = when (score) {
        in 90.00 .. 100.00 -> "A"
        in 80.00 .. 89.00 -> "B"
        in 70.00 .. 79.00 -> "C"
        in 60.00 .. 69.00 -> "D"
        in 50.00 .. 59.00 -> "E"
        in 00.00 .. 49.00 -> "F"
        else -> "Invalid Score"
    }

    println("You got $score in your exam, with $grade grade.")
}