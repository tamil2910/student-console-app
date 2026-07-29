package airtribe.learntrack.ui;
import java.util.Scanner;

import airtribe.learntrack.controller.StudentController;
import airtribe.learntrack.entity.Student;
import airtribe.learntrack.service.StudentService;

public class MenuUI {

  private static Student student = new Student();
  private static StudentController studentController = new StudentController(new StudentService());
  private static final Scanner scanner = new Scanner(System.in);

  public MenuUI() {}

  public MenuUI(int menuOption, StudentController studentController, Student student) {
    MenuUI.student = student;
    MenuUI.studentController = studentController;
  }

  public void displayMainMenu() {
    System.out.println("Welcome to the Menu Controller!");
    System.out.println("Please select an option:");
    System.out.println("1. Student Management");
    System.out.println("2. Course Management");
    System.out.println("3. Entrollment Management");
    System.out.println("4. Exit");

    int menuOption = scanner.nextInt();
    scanner.nextLine(); // Consume the newline character
    this.displaySubMenu(menuOption);
    // scanner.close();
  }



  public void displaySubMenu(int menuOption) {
    switch (menuOption) {
      case 1:
        System.out.println("Student Management Selected");
        StudentMenuUI studentMenuUI = new StudentMenuUI(student, studentController);
        studentMenuUI.displayStudentMenu();
        break;
      case 2:
        System.out.println("Course Management Selected");
        break;
      case 3:
        System.out.println("Enrollment Management Selected");
        break;
      case 4:
        System.out.println("Exiting...");
        scanner.close();
        break;
      default:
        System.out.println("Invalid Option");
        scanner.close();
        break;
    }
  }


}
