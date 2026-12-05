# CodeQuest

CodeQuest is a native Android quiz application
for learning programming fundamentals.

## Features

- 30 programming questions
- Random quizzes with 10 questions
- Immediate answer feedback
- Educational explanations
- Points and percentage calculation
- Personal high score
- Repetition of incorrect answers
- Offline functionality

## Technologies

- Kotlin
- Android SDK 35
- Java 17
- Gradle 8.9
- Material Design
- SharedPreferences
- JUnit 4

## Architecture

The application contains three Android
activities: MainActivity, QuizActivity
and ResultActivity.

QuizEngine handles the application logic.
QuestionRepository provides the questions.
ScoreRepository manages the personal best.

## Build

Run:

./gradlew :app:assembleDebug

The APK is generated in:

app/build/outputs/apk/debug/

## Testing

Run:

./gradlew :app:testDebugUnitTest

The development test run completed with
12 passed tests and zero failures.

Manual testing was performed on an
Android smartphone.

## Limitations

The application uses a fixed local
question bank and does not support
online accounts or cloud synchronization.

## Academic project

IU International University of Applied Sciences

Mobile Software Engineering II

Course code: DLBCSEMSE02

Task 2: Develop a Quizzing App
