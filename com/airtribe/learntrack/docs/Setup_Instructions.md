# Setup Instructions

## 1. Project Overview

This project is a Java console application for basic learning-management operations.

Features:
- Student management: create, list, update, delete
- Course management: create, list, update, delete
- Enrollment management: create, list, update, delete

The application uses in-memory storage (no database), so data exists only for the current run.

## 2. Prerequisites

- Operating system: Windows, Linux, or macOS
- Java JDK: 21 or later
- Git installed and configured
- Terminal access (PowerShell, Command Prompt, Bash, or similar)
- Optional: VS Code with Java extensions

## 3. Verify Java Installation

Run these commands:

   java -version
   javac -version

Expected result: both commands should print a valid Java version.

## 4. Get the Code from GitHub

### Option A: First-time setup on a new machine

1. Clone the repository:

   git clone <your-repository-url>

2. Move into project folder:

   cd student-console-app

### Option B: Repository already exists locally

1. Open terminal in your local repository.
2. Pull latest code:

   git pull origin master

Note:
- Replace master with your active branch name if your repository uses main or another branch.

## 5. Folder Structure (Important)

- src contains App.java (entry point)
- com contains project packages (controller, service, entity, ui, exception)
- bin is generated during compilation and is not pushed to GitHub

Important:
- After clone/pull, it is normal if bin does not exist.
- You must compile locally to generate bin and .class files.

## 6. Compile the Project

From the project root, compile all source files.

PowerShell:

   $sources = @("src\App.java") + (Get-ChildItem -Path com -Recurse -Filter *.java | ForEach-Object { $_.FullName })
   javac -d bin $sources

If compilation succeeds, no error output is shown and class files are created under bin.

## 7. Run the Application

Run from project root:

   java -cp bin App

Expected startup behavior:
- Program prints Hello, World!
- Main menu appears with Student, Course, Enrollment, and Exit options

## 8. Suggested Manual Test Flow

1. Create one student.
2. Create one course.
3. Create one enrollment using existing student and course IDs.
4. List students, courses, and enrollments.
5. Update one student, one course, and one enrollment.
6. Delete one student, one course, and one enrollment.

## 9. Input and Validation Behavior

- Menu options and IDs validate numeric input.
- Services validate required payload fields and positive IDs.
- Custom exceptions are used for domain-specific validation and input failures.

## 10. Troubleshooting

### A) javac command not found
- Cause: JDK not installed or PATH not set.
- Fix: Install JDK and add it to PATH.

### B) Could not find or load main class App
- Cause: compile step failed or wrong classpath.
- Fix: recompile all files, then run with java -cp bin App.

### C) bin folder missing after clone/pull
- Cause: expected behavior (bin is ignored in Git and not committed).
- Fix: run compile step to generate bin locally.

### D) Student ID / Course ID not found in enrollment
- Cause: IDs do not exist in current runtime memory.
- Fix: create student/course first in the same run, then enroll.

### E) Invalid menu input causes error
- Cause: non-numeric input where number is expected.
- Fix: enter valid numeric menu options and IDs.

## 11. Submission Checklist

- Project compiles without errors.
- Application runs from terminal.
- CRUD works for student, course, and enrollment.
- Documentation includes setup, JVM basics, and design notes.
- Generated build artifacts (bin, class files) are ignored by git.
