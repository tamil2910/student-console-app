# JVM Basics

## 1. JDK vs JRE vs JVM

- JDK (Java Development Kit)
	Complete toolkit for building Java applications. Includes compiler (javac), runtime tools, debugger tools, and standard libraries.

- JRE (Java Runtime Environment)
	Runtime package used to run Java applications. Includes JVM and core libraries.

- JVM (Java Virtual Machine)
	Execution engine that runs Java bytecode. The JVM abstracts OS and hardware differences.

In development, we use JDK because we need both compile and run capabilities.

## 2. Java Build and Execution Flow

This project follows the standard Java flow:

1. Write source code in .java files.
2. Compile with javac to generate .class bytecode files.
3. Run the bytecode using java command on JVM.

For this project:
- Entry point class: App
- Main method starts MenuUI and application flow.

## 3. What is Bytecode?

Bytecode is an intermediate platform-neutral instruction format stored in .class files.

Why it matters:
- The same bytecode can run on any environment that has a compatible JVM.
- This provides portability without changing source code.

## 4. Write Once, Run Anywhere

Meaning:
- Source code is written once.
- Compiled to bytecode once.
- Bytecode runs on different systems (Windows/Linux/macOS) using JVM for that system.

Practical note:
- OS-specific scripts may differ, but Java code itself remains unchanged.

## 5. JVM Memory Areas (High Level)

- Heap
	Stores objects created with new (for example Student, Course, Enrollment).

- Stack
	Stores method call frames, local variables, and references.

- Method Area / Metaspace
	Stores class metadata and runtime constants.

- PC Register and Native Method Stack
	Internal runtime structures for instruction tracking and native calls.

## 6. Class Loading in This Project

At runtime, JVM class loader loads classes as needed:
- App class loads first.
- UI classes load when menus are used.
- Controller/service/entity classes load when corresponding operations are executed.

## 7. Garbage Collection Basics

JVM automatically frees heap memory for objects no longer referenced.

In this project:
- CRUD objects are created in service/UI layers.
- When objects become unreachable, GC can reclaim memory.

## 8. Exception Handling and JVM

Java exceptions are JVM-supported control flow for abnormal cases.

This project uses:
- Built-in exceptions (like InputMismatchException) for invalid console input.
- Custom runtime exceptions (ValidationException, InvalidInputException, etc.) for domain validation and clearer error reporting.

## 9. Why This Matters for Submission

- Shows understanding of runtime behavior, not only source code.
- Connects theory (JVM internals) with actual project implementation.
- Explains portability and execution model used by the console application.
