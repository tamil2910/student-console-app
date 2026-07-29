package airtribe.learntrack.ui;

import java.util.List;
import java.util.Scanner;

import airtribe.learntrack.controller.StudentController;
import airtribe.learntrack.entity.Student;
import airtribe.learntrack.service.StudentService;

public class StudentMenuUI {

  private static Student student = new Student();
  private static StudentController studentController = new StudentController(new StudentService());
  private static final Scanner scanner = new Scanner(System.in);

  public StudentMenuUI() {}

  public StudentMenuUI(Student student, StudentController studentController) {
    StudentMenuUI.student = student;
    StudentMenuUI.studentController = studentController;
  }

  public void displayStudentMenu() {
    System.out.println("Please select an option from the Student Management Menu:");
    System.out.println("1. Create Student");
    System.out.println("2. List Students");
    System.out.println("3. Back to Main Menu");

    int studentMenuOption = scanner.nextInt();
    scanner.nextLine(); // Consume the newline character

    switch (studentMenuOption) {
      case 1:
        System.out.println("Create Student Selected");
        this.createStudent();
        break;
      case 2:
        System.out.println("List Students Selected");
        this.listStudents();
        break;
      case 3:
        System.out.println("Back to Main Menu Selected");
        new MenuUI().displayMainMenu();
        break;
      default:
        System.out.println("Invalid Option");
        break;
    }
  }

  public void createStudent() {
    String firstName = getValidFirstName();
    String lastName = getValidLastName();
    String email = getValidEmail();
    String batch = getValidBatch();

    StudentMenuUI.student.setFirstName(firstName);
    StudentMenuUI.student.setLastName(lastName);
    StudentMenuUI.student.setEmail(email);
    StudentMenuUI.student.setBatch(batch);

    Student createdStudent = StudentMenuUI.studentController.createStudent(StudentMenuUI.student);
    if (createdStudent != null) {
      System.out.println("Student created successfully: " + createdStudent.getFirstName() + " " + createdStudent.getLastName());
    } else {
      System.out.println("Failed to create student.");
    }
    this.displayStudentMenu();
  }

  public String getValidFirstName() {
    String firstName;
    while (true) {
      System.out.println("Enter First Name:");
      firstName = scanner.nextLine();
      if (firstName != null && !firstName.trim().isEmpty()) {
        break;
      }
      System.out.println("First Name cannot be empty. Please enter again.");
    }
    // scanner.close();
    return firstName;
  }

  public String getValidLastName() {
    String lastName;
    while (true) {
      System.out.println("Enter Last Name:");
      lastName = scanner.nextLine();
      if (lastName != null && !lastName.trim().isEmpty()) {
        break;
      }
      System.out.println("Last Name cannot be empty. Please enter again.");
    }
    // scanner.close();
    return lastName;
  }

  public String getValidEmail() {
    String email;
    while (true) {
      System.out.println("Enter Email:");
      email = scanner.nextLine();
      if (email != null && !email.trim().isEmpty()) {
        break;
      }
      System.out.println("Email cannot be empty. Please enter again.");
    }
    // scanner.close();
    return email;
  }

  public String getValidBatch() {
    String batch;
    while (true) {
      System.out.println("Enter Batch:");
      batch = scanner.nextLine();
      if (batch != null && !batch.trim().isEmpty()) {
        break;
      }
      System.out.println("Batch cannot be empty. Please enter again.");
    }
    // scanner.close();
    return batch;
  }

  public void listStudents() {
    List<Student> allStudents = StudentMenuUI.studentController.studentsList();
    for (Student student : allStudents) {
      System.out.println("Students: ");
      System.out.println("ID: " + student.getId() + ",\n Name: " + student.getFirstName() + " " + student.getLastName() + ",\n Email: " + student.getEmail() + ",\n Batch: " + student.getBatch());
      System.out.println("-----------------------------------");
    }

    this.displayStudentMenu();
  }

}
