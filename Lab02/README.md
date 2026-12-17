# Lab 2 - Kotlin Fundamentals and Your First Jetpack Compose Screens

- Student: Rimas Alotaibi (2240007748)
- Package name: `edu.iau.cshj.csc402.lab2`

## Structure

```
Lab02/
  part-a/   Kotlin tasks 1-5 (Task1.kt ... Task5.kt, Main.kt runs all of them)
  part-b/   Android Studio project for tasks 6-11
```

`part-a/console-output.txt` has the console output of tasks 1-5.

In `part-b` the app opens on a menu with one button per task (6 to 11). The back button returns to the menu.

| Task | File | Composable |
|---|---|---|
| 6 | `WelcomeScreen.kt` | `WelcomeScreen()` |
| 7 | `StudentIdScreen.kt` | `StudentIdScreen()`, `StatItem()` |
| 8 | `CounterScreen.kt` | `AttendanceCounter()` |
| 9 | `GreetingScreen.kt` | `GreetingCard()` |
| 10 | `CourseListScreen.kt` | `CourseListScreen()`, `CourseRow()` |
| 11 | `TaskTrackerScreen.kt` | `TaskTrackerScreen()`, `TaskRow()` |

The shared colours are in `ui/theme/LabColors.kt`.

## Answers

**Q1.** Only `studentsEnrolled` is a `var`, because students can still add or drop the course. The others never change, so they are `val`. Reassigning `courseCode` gives the compiler error "Val cannot be reassigned".

**Q2.** Named arguments show what each value means at the call site, for example `finalMark(finalExam = 85.0, quizzes = 80.0, project = 90.0)`. Six months later nobody has to remember the parameter order, and two numbers cannot be swapped by mistake.

**Q4.** `nickname!!.length` throws `NullPointerException` on that line because `nickname` is null. `!!` turns a compile-time safety check into a runtime crash, so the safe call `?.` with the Elvis operator `?:` is used instead.

**Q5.** No. `copy(credits = 4)` creates a new `Course`; the original in the list still has 3 credits. Data class properties are `val`, so objects are not changed in place.

**Q7.** `LazyColumn` only composes the rows that are visible on screen, while a `Column` with `verticalScroll` composes every row at once. For long lists LazyColumn uses less memory and stays fast.

## Screenshots

<img src="screenshots/00-task-menu.png" width="220" alt="00-task-menu">
<img src="screenshots/06-welcome-screen.png" width="220" alt="06-welcome-screen">
<img src="screenshots/07-student-id-card.png" width="220" alt="07-student-id-card">
<img src="screenshots/08-attendance-counter.png" width="220" alt="08-attendance-counter">
<img src="screenshots/09-greeting-card.png" width="220" alt="09-greeting-card">
<img src="screenshots/10-course-list.png" width="220" alt="10-course-list">
<img src="screenshots/11-task-tracker.png" width="220" alt="11-task-tracker">
