package sa.edu.iau.cshj.studyplanner.model

val sampleTasks = listOf(
    StudyTask(1, "Lab 7 task list", "CSC 402"),
    StudyTask(2, "Revise Lecture 7 slides", "CSC 402"),
    StudyTask(3, "Graduation project report", "CSC 401", isDone = true),
    StudyTask(4, "Practice SQL joins", "CSC 311"),
    StudyTask(5, "Read chapter 4 summary", "CSC 231")
)

fun findTask(id: Int): StudyTask? = sampleTasks.firstOrNull { it.id == id }
