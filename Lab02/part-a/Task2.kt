fun greetStudent(name: String, course: String = "CSC 402"): String {
    return "Welcome to $course, $name!"
}

fun finalMark(quizzes: Double, project: Double, finalExam: Double): Double =
    quizzes * 0.10 + project * 0.70 + finalExam * 0.20

fun printBanner(title: String, width: Int = 40) {
    println("-".repeat(width))
    println(title)
    println("-".repeat(width))
}

fun task2() {
    println(greetStudent("Rimas"))
    println(greetStudent("Rimas", "CSC 401"))

    val positional = finalMark(80.0, 90.0, 85.0)
    val named = finalMark(finalExam = 85.0, quizzes = 80.0, project = 90.0)
    println("Positional: $positional")
    println("Named: $named")

    printBanner("CSC 402 Lab 2")
}
