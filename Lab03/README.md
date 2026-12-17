# Lab 3 - Layouts, Modifiers and Material Design 3

- Student: Rimas Alotaibi (2240007748)
- Package name: `edu.iau.cshj.csc402.lab3`

| Task | File | What it shows |
|---|---|---|
| 1-2 | `ProfileCard.kt` | `Student` data class and `StudentCard(student, modifier)` built with Card, Column, Row and HorizontalDivider |
| 3 | `ProfileCard.kt` | `StudentAvatar`: a Box that stacks the initials circle and a status dot |
| 4 | `ModifierOrder.kt` | The three modifier chains in one preview |
| 5-6 | `ProfileCard.kt` | Colours from `MaterialTheme.colorScheme` and styles from `MaterialTheme.typography` (no hex values, no raw sp) |
| 7 | `ProfileCard.kt` | Light and dark previews of the same card |
| 8 | `ProfileScreen.kt` | Scaffold with TopAppBar "My Profile" and a FAB; previews with innerPadding ignored and applied |
| 9 | `ui/theme` | Team theme generated from one source colour, teal `#0D5C5C` (our Enarah app colour) |
| 10 | `StudentList.kt` | The reusable `StudentCard` rendered in a LazyColumn |

## Task 4 prediction

| Chain | Modifiers | Result |
|---|---|---|
| A | `background(...).padding(24.dp)` | 2 - the colour fills the whole area and the content is inset |
| B | `padding(24.dp).background(...)` | 1 - a colour block with a clear gap around it |
| C | `clip(...).background(...)` | 3 - a colour block with rounded corners |

Modifiers are applied in order from the outside in. Padding before background shrinks the area that gets painted; background before padding paints the full area and then moves the content in.

## Answers

**Q1.** `verticalArrangement` on the Column spreads the children along the Column's own direction, which is vertical. `verticalAlignment` on the Row moves the children sideways to the Row's direction, centring them vertically. If the outer Column became a Row, all lines of the card would sit side by side on one line.

## Screenshots

<img src="screenshots/01-profile-screen.png" width="220" alt="01-profile-screen">
