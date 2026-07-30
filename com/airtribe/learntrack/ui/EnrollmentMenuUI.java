package airtribe.learntrack.ui;
import airtribe.learntrack.service.StudentService;
import airtribe.learntrack.service.CourseService;
import airtribe.learntrack.exception.DependencyNotInitializedException;
import airtribe.learntrack.exception.InvalidInputException;
import airtribe.learntrack.exception.ValidationException;
import java.util.List;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import airtribe.learntrack.controller.EnrollmentController;
import airtribe.learntrack.entity.Enrollment;
import airtribe.learntrack.entity.Enrollment.EnrollmentStatus;
import airtribe.learntrack.service.EnrollmentService;

public class EnrollmentMenuUI {

  private static Enrollment enrollment = new Enrollment();
  private static EnrollmentController enrollmentController = new EnrollmentController(new EnrollmentService());
  private StudentService studentService;
  private CourseService courseService;
  private static final Scanner scanner = new Scanner(System.in);

  // public EnrollmentMenuUI() {}

  public EnrollmentMenuUI(Enrollment enrollment, EnrollmentController enrollmentController, StudentService studentService, CourseService courseService) {
    EnrollmentMenuUI.enrollment = enrollment;
    EnrollmentMenuUI.enrollmentController = enrollmentController;
    this.studentService = studentService;
    this.courseService = courseService;
  }

  public void displayEnrollmentMenu() {
    System.out.println("Please select an option from the Enrollment Management Menu:");
    System.out.println("1. Create Enrollment");
    System.out.println("2. List Enrollments");
    System.out.println("3. Update Enrollment");
    System.out.println("4. Delete Enrollment");
    System.out.println("5. Back to Main Menu");

    int studentMenuOption;
    try {
      studentMenuOption = scanner.nextInt();
      scanner.nextLine(); // Consume the newline character
    } catch (InputMismatchException e) {
      scanner.nextLine();
      System.out.println("Invalid option. Please enter a valid number.");
      this.displayEnrollmentMenu();
      return;
    }

    switch (studentMenuOption) {
      case 1:
        System.out.println("Create Enrollment Selected");
        this.createEnrollment();
        break;
      case 2:
        System.out.println("List Enrollments Selected");
        this.listEnrollments();
        break;
      case 3:
        System.out.println("Update Enrollment Selected");
        this.updateEnrollment();
        break;
      case 4:
        System.out.println("Delete Enrollment Selected");
        this.deleteEnrollment();
        break;
      case 5:
        System.out.println("Back to Main Menu Selected");
        new MenuUI().displayMainMenu();
        break;
      default:
        System.out.println("Invalid Option");
        break;
    }
  }

  public void createEnrollment() {
    try {
      int studentId = getValidStudentId();
      int courseId = getValidCourseId();
      Date enrollmentDate = getValidEnrollmentDate();
      EnrollmentStatus status = getValidStatus();

      Enrollment enrollment = new Enrollment(studentId, courseId, enrollmentDate, status);
      Enrollment createdEnrollment = EnrollmentMenuUI.enrollmentController.createEnrollment(enrollment);
      if (createdEnrollment != null) {
        System.out.println("Enrollment created successfully: " + createdEnrollment.getId());
      } else {
        System.out.println("Failed to create enrollment.");
      }
    } catch (ValidationException | DependencyNotInitializedException | InvalidInputException e) {
      System.out.println(e.getMessage());
    }
    this.displayEnrollmentMenu();
  }

  public int getValidStudentId() {
    if (studentService == null) {
      throw new DependencyNotInitializedException("Student service is not initialized.");
    }
    while (true) {
      System.out.println("Enter Student ID:");
      int studentId;
      try {
        studentId = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
      } catch (InputMismatchException e) {
        scanner.nextLine();
        throw new InvalidInputException("Student ID must be a number.", e);
      }

      if (studentId <= 0) {
        System.out.println("Student ID must be a positive integer. Please enter again.");
        continue;
      }

      if (studentService.readById(studentId) != null) {
        return studentId;
      }

      System.out.println("Student ID does not exist. Please enter again.");
    }
  }

  public int getValidCourseId() {
    if (courseService == null) {
      throw new DependencyNotInitializedException("Course service is not initialized.");
    }
    while (true) {
      System.out.println("Enter Course ID:");
      int courseId;
      try {
        courseId = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
      } catch (InputMismatchException e) {
        scanner.nextLine();
        throw new InvalidInputException("Course ID must be a number.", e);
      }

      if (courseId <= 0) {
        System.out.println("Course ID must be a positive integer. Please enter again.");
        continue;
      }

      if (courseService.readById(courseId) != null) {
        return courseId;
      }

      System.out.println("Course ID does not exist. Please enter again.");
    }
  }

  public Date getValidEnrollmentDate() {
    Date enrollmentDate;
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    dateFormat.setLenient(false);
    while (true) {
      System.out.println("Enter Enrollment Date (dd-MM-yyyy):");
      String dateInput = scanner.nextLine();
      try {
        enrollmentDate = dateFormat.parse(dateInput);
        break;
      } catch (ParseException e) {
        System.out.println("Invalid date format. Please enter again.");
      }
    }
    return enrollmentDate;
  }

  public EnrollmentStatus getValidStatus() {
    while (true) {
      System.out.println("Enter Status (ACTIVE, COMPLETED, CANCELLED):");
      String statusInput = scanner.nextLine().toUpperCase();
      try {
        return EnrollmentStatus.valueOf(statusInput);
      } catch (IllegalArgumentException e) {
        System.out.println("Invalid status. Please enter again.");
      }
    }
  }

  public void listEnrollments() {
    List<Enrollment> allEnrollments = EnrollmentMenuUI.enrollmentController.enrollmentsList();
    for (Enrollment enrollment : allEnrollments) {
      System.out.println("Enrollments: ");
      System.out.println("ID: " + enrollment.getId() + ",\n Student ID: " + enrollment.getStudentId() + ",\n Course ID: " + enrollment.getCourseId() + ",\n Enrollment Date: " + enrollment.getEnrollmentDate() + ",\n Status: " + enrollment.getStatus());
      System.out.println("-----------------------------------");
    }

    this.displayEnrollmentMenu();
  }

  public void updateEnrollment() {
    try {
      int enrollmentId = getValidEnrollmentIdInput();
      Enrollment existingEnrollment = EnrollmentMenuUI.enrollmentController.getItemById(enrollmentId);
      if (existingEnrollment == null) {
        System.out.println("Enrollment with ID " + enrollmentId + " not found.");
        this.displayEnrollmentMenu();
        return;
      }

      int studentId = getValidStudentId();
      int courseId = getValidCourseId();
      Date enrollmentDate = getValidEnrollmentDate();
      EnrollmentStatus status = getValidStatus();

      Enrollment updatedPayload = new Enrollment(studentId, courseId, enrollmentDate, status);
      Enrollment updatedEnrollment = EnrollmentMenuUI.enrollmentController.updateEnrollment(enrollmentId, updatedPayload);
      if (updatedEnrollment != null) {
        System.out.println("Enrollment updated successfully: " + updatedEnrollment.getId());
      } else {
        System.out.println("Failed to update enrollment.");
      }
    } catch (ValidationException | DependencyNotInitializedException | InvalidInputException e) {
      System.out.println(e.getMessage());
    }

    this.displayEnrollmentMenu();
  }

  public void deleteEnrollment() {
    int enrollmentId = getValidEnrollmentIdInput();
    try {
      Boolean deleted = EnrollmentMenuUI.enrollmentController.deleteEnrollment(enrollmentId);
      if (deleted) {
        System.out.println("Enrollment deleted successfully.");
      } else {
        System.out.println("Enrollment with ID " + enrollmentId + " not found.");
      }
    } catch (ValidationException e) {
      System.out.println(e.getMessage());
    }

    this.displayEnrollmentMenu();
  }

  private int getValidEnrollmentIdInput() {
    while (true) {
      System.out.println("Enter Enrollment ID:");
      try {
        int enrollmentId = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        if (enrollmentId > 0) {
          return enrollmentId;
        }
        System.out.println("Enrollment ID must be a positive integer. Please enter again.");
      } catch (InputMismatchException e) {
        scanner.nextLine();
        System.out.println("Enrollment ID must be a number. Please enter again.");
      }
    }
  }

}
