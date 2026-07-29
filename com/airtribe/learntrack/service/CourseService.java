package airtribe.learntrack.service;

import java.util.List;

import airtribe.learntrack.entity.Course;
import airtribe.learntrack.util.Utility;

public class CourseService extends BaseService<Course> implements CrudMethodsInterface<Course> {

  public CourseService() {
    super(new Course());
  }

  @Override
  public Course create(Course payload) {
    // Implementation here
    Course course  = new Course();
    course.setCourseName(payload.getCourseName());
    course.setDescription(payload.getDescription());
    course.setId(Utility.getNextCourseId());
    return addItem(course);
  }

  @Override
  public Course update(int id, Course payload) {
    // Implementation here
    Course course  = new Course();
    course.setCourseName(payload.getCourseName());
    course.setDescription(payload.getDescription());
    course.setId(id);
    return updateItem(id, course);
  }

  @Override
  public List<Course> readAll() {
    return getAllItems();
  }

  @Override
  public Course readById(int id) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'readById'");
  }

  @Override
  public Boolean delete(int id) {
    return deleteItem(id);
  }
}
