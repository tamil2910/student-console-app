package airtribe.learntrack.controller;

import java.util.List;

import airtribe.learntrack.entity.Course;
import airtribe.learntrack.service.CourseService;

public class CourseController {

  private final CourseService courseService;
  
  public CourseController(CourseService courseService) {
    this.courseService = courseService;
  }

  public Course createCourse(Course course) {
    return this.courseService.create(course);
  }

  public Course updateCourse(int id, Course course) {
    return this.courseService.update(id, course);
  }

  public List<Course> coursesList() {
    return this.courseService.readAll();
  }

  public Course getItemById(int id) {
    return this.courseService.readById(id);
  }

  public Boolean deleteCourse(int id) {
    return this.courseService.delete(id);
  }
}
