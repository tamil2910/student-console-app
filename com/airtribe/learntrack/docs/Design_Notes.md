# Design Notes

## 1) Why I used ArrayList instead of array

I used ArrayList in the service layer (BaseService) because this project performs CRUD operations where collection size changes at runtime.

Reasons:
- Dynamic size: no need to predefine capacity.
- Simpler create and delete operations with add/remove.
- Cleaner implementation for readAll and update/delete workflows.
- Less bug-prone than manual array resizing and shifting logic.

If a fixed array were used, we would need extra code for capacity checks, manual shifting after delete, and item count tracking.

## 2) Where static members are used and why

Static members are used in two main places:

- Utility class:
  - static counters: studentIdCounter, courseIdCounter, enrollmentIdCounter
  - static methods: getNextStudentId, getNextCourseId, getNextEnrollmentId

Why:
- ID generation must be shared globally in a single application run.

- Menu/UI wiring classes:
  - MenuUI has static shared service and controller instances.
  - StudentMenuUI, CourseMenuUI, and EnrollmentMenuUI use static controller references and scanner references.

Why:
- Ensures the same in-memory services are reused across menus.
- Prevents accidental creation of isolated stores while navigating between menu screens.

## 3) Where inheritance is used and what I gained

Inheritance is used in both entity and service layers.

Entity inheritance:
- Student, Course, Enrollment extend BaseModel.
- BaseModel provides common fields like id, createdAt, and updatedAt.

What I gained:
- Common fields in one place.
- Less duplication across entity classes.
- Consistent ID handling across models.

Service inheritance:
- StudentService, CourseService, EnrollmentService extend BaseService<T extends BaseModel>.

What I gained:
- Reusable core CRUD helpers (add, update, delete, list, find by id).
- Reduced duplicate code across services.
- Easier maintenance because shared logic stays centralized.
