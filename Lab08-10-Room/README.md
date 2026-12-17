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

See the `screenshots` folder.
