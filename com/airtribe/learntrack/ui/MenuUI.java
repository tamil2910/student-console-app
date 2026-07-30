package airtribe.learntrack.ui;

import java.util.Scanner;

import airtribe.learntrack.controller.CourseController;
import airtribe.learntrack.controller.EnrollmentController;
import airtribe.learntrack.controller.StudentController;
import airtribe.learntrack.entity.Course;
import airtribe.learntrack.entity.Enrollment;
import airtribe.learntrack.entity.Student;
import airtribe.learntrack.service.CourseService;
import airtribe.learntrack.service.EnrollmentService;
import airtribe.learntrack.service.StudentService;

public class MenuUI {

  private static final StudentService studentService = new StudentService();
  private static final CourseService courseService = new CourseService();
  private static final EnrollmentService enrollmentService = new EnrollmentService();

  private static final StudentController studentController = new StudentController(studentService);
  private static final CourseController courseController = new CourseController(courseService);
  private static final EnrollmentController enrollmentController = new EnrollmentController(enrollmentService);

  private static final StudentMenuUI studentMenuUI = new StudentMenuUI(new Student(), studentController);
  private static final CourseMenuUI courseMenuUI = new CourseMenuUI(new Course(), courseController);
  private static final EnrollmentMenuUI enrollmentMenuUI = new EnrollmentMenuUI(new Enrollment(), enrollmentController, studentService, courseService);
  private static final Scanner scanner = new Scanner(System.in);

  public MenuUI() {}

  public void displayMainMenu() {
    System.out.println("Welcome to the Menu Controller!");
    System.out.println("Please select an option:");
    System.out.println("1. Student Management");
    System.out.println("2. Course Management");
    System.out.println("3. Enrollment Management");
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
        studentMenuUI.displayStudentMenu();
        break;
      case 2:
        System.out.println("Course Management Selected");
        courseMenuUI.displayCourseMenu();
        break;
      case 3:
        System.out.println("Enrollment Management Selected");
        enrollmentMenuUI.displayEnrollmentMenu();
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
