package airtribe.learntrack.service;

import java.util.List;

import airtribe.learntrack.entity.Course;
import airtribe.learntrack.exception.ValidationException;
import airtribe.learntrack.util.Utility;

public class CourseService extends BaseService<Course> implements CrudMethodsInterface<Course> {

  public CourseService() {
    super(new Course());
  }

  @Override
  public Course create(Course payload) {
    validateCoursePayload(payload);
    Course course  = new Course();
    course.setCourseName(payload.getCourseName());
    course.setDescription(payload.getDescription());
    course.setDurationInWeeks(payload.getDurationInWeeks());
    course.setId(Utility.getNextCourseId());
    return addItem(course);
  }

  @Override
  public Course update(int id, Course payload) {
    if (id <= 0) {
      throw new ValidationException("Course id must be a positive integer.");
    }
    validateCoursePayload(payload);
    Course course  = new Course();
    course.setCourseName(payload.getCourseName());
    course.setDescription(payload.getDescription());
    course.setDurationInWeeks(payload.getDurationInWeeks());
    course.setId(id);
    return updateItem(id, course);
  }

  @Override
  public List<Course> readAll() {
    return getAllItems();
  }

  @Override
  public Course readById(int id) {
    if (id <= 0) {
      throw new ValidationException("Course id must be a positive integer.");
    }
    for (Course course : readAll()) {
      if (course.getId() == id) {
        return course;
      }
    }
    return null;
  }

  @Override
  public Boolean delete(int id) {
    if (id <= 0) {
      throw new ValidationException("Course id must be a positive integer.");
    }
    return deleteItem(id);
  }

  private void validateCoursePayload(Course payload) {
    if (payload == null) {
      throw new ValidationException("Course payload cannot be null.");
    }
    if (isBlank(payload.getCourseName())) {
      throw new ValidationException("Course name cannot be empty.");
    }
    if (isBlank(payload.getDescription())) {
      throw new ValidationException("Course description cannot be empty.");
    }
    if (payload.getDurationInWeeks() <= 0) {
      throw new ValidationException("Course duration must be greater than zero.");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }
}
