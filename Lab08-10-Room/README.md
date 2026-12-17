# Study Planner Today app - Lecture 8 and Lecture 10 build guides

- Student: Rimas Alotaibi (2240007748)
- Package name: `sa.edu.iau.cshj.studyplanner`

Lecture 8 built the Today screen with a ViewModel and `StateFlow`. Lecture 10 replaced the fake repository with a Room database, so tasks are saved and still there after the app is closed.

| File | Role |
|---|---|
| `StudyTask.kt` | Room entity (table `study_tasks`) |
| `StudyTaskDao.kt` | Queries: get all tasks as a Flow, insert, update, delete |
| `StudyDatabase.kt` | The Room database, one instance for the whole app |
| `TaskRepository.kt` | The only class the ViewModel uses to read and write tasks |
| `TodayUiState.kt` | Everything the screen needs to draw |
| `TodayViewModel.kt` | Holds the state and handles add and tick events |
| `TodayScreen.kt` | `TodayRoute`, `TodayScreen`, `TaskRow`, `AddTaskRow` |

## Screenshots

<img src="screenshots/01-empty-list.png" width="220" alt="01-empty-list">
<img src="screenshots/02-two-tasks-added.png" width="220" alt="02-two-tasks-added">
<img src="screenshots/03-task-ticked.png" width="220" alt="03-task-ticked">
<img src="screenshots/04-after-restart-saved.png" width="220" alt="04-after-restart-saved">
