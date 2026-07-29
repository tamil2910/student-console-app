package airtribe.learntrack.ui;

import java.util.List;
import java.util.Scanner;

import airtribe.learntrack.controller.CourseController;
import airtribe.learntrack.entity.Course;
import airtribe.learntrack.service.CourseService;

public class CourseMenuUI {

  private static Course course = new Course();
  private static CourseController courseController = new CourseController(new CourseService());
  private static final Scanner scanner = new Scanner(System.in);

  public CourseMenuUI() {}

  public CourseMenuUI(Course course, CourseController courseController) {
    CourseMenuUI.course = course;
    CourseMenuUI.courseController = courseController;
  }

  public void displayCourseMenu() {
    System.out.println("Please select an option from the Course Management Menu:");
    System.out.println("1. Create Course");
    System.out.println("2. List Courses");
    System.out.println("3. Back to Main Menu");

    int courseMenuOption = scanner.nextInt();
    scanner.nextLine(); // Consume the newline character

    switch (courseMenuOption) {
      case 1:
        System.out.println("Create Course Selected");
        this.createCourse();
        break;
      case 2:
        System.out.println("List Courses Selected");
        this.listCourses();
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

  public void createCourse() {
    String courseName = getValidCourseName();
    String description = getValidDescription();
    int durationInWeeks = getValidDurationInWeeks();

    CourseMenuUI.course.setCourseName(courseName);
    CourseMenuUI.course.setDescription(description);
    CourseMenuUI.course.setDurationInWeeks(durationInWeeks);

    Course createdCourse = CourseMenuUI.courseController.createCourse(CourseMenuUI.course);
    if (createdCourse != null) {
      System.out.println("Course created successfully: " + createdCourse.getCourseName());
    } else {
      System.out.println("Failed to create course.");
    }
    this.displayCourseMenu();
  }

  public String getValidCourseName() {
    String courseName;
    while (true) {
      System.out.println("Enter Course Name:");
      courseName = scanner.nextLine();
      if (courseName != null && !courseName.trim().isEmpty()) {
        break;
      }
      System.out.println("Course Name cannot be empty. Please enter again.");
    }
    // scanner.close();
    return courseName;
  }

  public String getValidDescription() {
    String description;
    while (true) {
      System.out.println("Enter Description:");
      description = scanner.nextLine();
      if (description != null && !description.trim().isEmpty()) {
        break;
      }
      System.out.println("Description cannot be empty. Please enter again.");
    }
    // scanner.close();
    return description;
  }

  public int getValidDurationInWeeks() {
    while (true) {
      System.out.println("Enter Course Duration in Weeks:");
      int durationInWeeks = scanner.nextInt();
      if (durationInWeeks > 0) {
        return durationInWeeks;
      }
      System.out.println("Duration in Weeks must be a positive number. Please enter again.");
    }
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

  public void listCourses() {
    List<Course> allCourses = CourseMenuUI.courseController.coursesList();
    for (Course course : allCourses) {
      System.out.println("Courses: ");
      System.out.println("ID: " + course.getId() + ",\n Name: " + course.getCourseName() + ",\n Description: " + course.getDescription());
      System.out.println("-----------------------------------");
    }

    this.displayCourseMenu();
  }

}
