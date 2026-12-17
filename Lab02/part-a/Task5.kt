data class Course(val code: String, val title: String, val credits: Int, val days: String)

fun findCourse(list: List<Course>, code: String): String =
    list.firstOrNull { it.code == code }?.title ?: "Course not found"

fun task5() {
    val courses = listOf(
        Course("CSC 402", "Mobile Application Programming", 3, "Mon / Wed"),
        Course("CSC 311", "Database Systems", 4, "Sun / Tue"),
        Course("CSC 340", "Operating Systems", 3, "Mon / Wed"),
        Course("MATH 202", "Discrete Mathematics", 3, "Sun / Thu"),
        Course("ENG 214", "Technical Writing", 2, "Tue")
    )

    courses.forEach { println(it) }

    println(courses.filter { it.credits >= 3 })
    println(courses.map { it.code })
    println("Total credit hours: ${courses.sumOf { it.credits }}")

    println(findCourse(courses, "CSC 402"))
    println(findCourse(courses, "CSC 999"))

    val updated = courses[0].copy(credits = 4)
    println(updated)
    println(courses[0])
}
