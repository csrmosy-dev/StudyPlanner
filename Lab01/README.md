# Lab 1 - Creating Your First Android Project

- Application name: CSC402 Lab1
- Package name: `edu.iau.cshj.csc402.lab1`
- Template: Empty Activity (Compose), Kotlin DSL, minimum SDK API 24

## What I changed

- `res/values/strings.xml` holds `app_name`, `welcome_message` and `student_name`.
- `MainActivity.kt` shows both strings with `stringResource`, so no user-visible text is hard-coded in Kotlin.
- The INTERNET permission experiment from Task 3 was removed again, because the app does not use the network.
- `versionName` was changed to `1.1` in Task 4.

## Project tour (Task 2)

| File or folder | What it is for |
|---|---|
| `AndroidManifest.xml` | Declares the app's components, permissions and entry point to the Android system |
| `MainActivity.kt` | The single Activity and entry point of the app; `setContent` puts the Compose UI on screen |
| `ui/theme/Color.kt, Theme.kt, Type.kt` | The app's Material 3 colours, theme function and text styles |
| `res/drawable/` | Vector images, such as the two layers of the launcher icon |
| `res/mipmap/` | Holds the launcher icon at several screen densities |
| `res/values/strings.xml` | All user-visible text, so it can be translated without changing code |
| `build.gradle.kts (Project)` | Declares the plugins shared by every module |
| `build.gradle.kts (Module :app)` | Configures the app: SDK levels, application ID, version and dependencies |
| `settings.gradle.kts` | Names the project, lists its modules and the repositories Gradle downloads from |
| `gradle/libs.versions.toml` | The version catalogue: one place for every library and plugin version |

## Gradle settings (Task 4)

| Setting | My value | What it controls |
|---|---|---|
| namespace | `edu.iau.cshj.csc402.lab1` | The package used for the generated `R` class and code |
| applicationId | `edu.iau.cshj.csc402.lab1` | The unique ID of the app on a device and on the Play Store |
| compileSdk | 37 | The Android API version the code is compiled against |
| minSdk | 24 | The oldest Android version that can install the app |
| targetSdk | 37 | The version the app was tested against; Android applies that version's behaviour |
| versionCode | 1 | An internal number that must increase with every release |
| versionName | 1.1 | The version string users see |

## Answers

**Q1.** The `kotlin+java` node is a virtual group. On disk the files are in `app/src/main/java/edu/iau/cshj/csc402/lab1`. Android view groups files by purpose (manifests, code, resources, Gradle scripts) so they are easier to find, while Project view shows the real folders.

**Q2.** Removing the `<intent-filter>` with MAIN and LAUNCHER still lets the app install, but it has no icon in the launcher, so it cannot be opened. Adding the INTERNET permission only changes what the app is allowed to do; it was removed again because the app does not use the network.

**Q3.** minSdk 24 reaches almost all active devices (the wizard shows the exact percentage). A lower minSdk reaches more devices but means fewer new APIs without compatibility code; a higher one gives newer APIs but excludes older phones.

**Q4.** The first build is slower because Gradle downloads dependencies and compiles everything; the second build reuses the cache and only rebuilds what changed.

## Screenshots

<img src="screenshots/01-running-app.png" width="220" alt="01-running-app">
