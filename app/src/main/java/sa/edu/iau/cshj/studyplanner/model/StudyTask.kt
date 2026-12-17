package sa.edu.iau.cshj.studyplanner.model

data class StudyTask(
    val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)
