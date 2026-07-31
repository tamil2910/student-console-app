# Student Console App

## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).


## Project Description

Student Console App is a Java console-based application to manage:

- Students
- Courses
- Enrollments

The project follows a layered structure:

- UI layer: console menus and user input handling
- Controller layer: delegates actions from UI to services
- Service layer: business logic and CRUD operations
- Entity layer: domain models

Current capabilities:

- Student CRUD: create, list, update, delete
- Course CRUD: create, list, update, delete
- Enrollment CRUD: create, list, update, delete

Note: This app uses in-memory storage. Data is not persisted after the program exits.

## How to Compile and Run

### Prerequisites

- Java JDK 21 or above
- Terminal (PowerShell, CMD, or Bash)


### Compile

Run from project root:

```powershell
$sources = @("src\App.java") + (Get-ChildItem -Path com -Recurse -Filter *.java | ForEach-Object { $_.FullName })
javac -d bin $sources
```

### Run

Run from project root:

```powershell
java -cp bin App
```

If successful, the console shows the main menu for Student, Course, and Enrollment management.
