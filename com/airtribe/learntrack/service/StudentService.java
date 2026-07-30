package airtribe.learntrack.service;

import java.util.List;

import airtribe.learntrack.entity.Student;
import airtribe.learntrack.exception.ValidationException;
import airtribe.learntrack.util.Utility;

public class StudentService extends BaseService<Student> implements CrudMethodsInterface<Student> {

  public StudentService() {
    super(new Student());
  }

  @Override
  public Student create(Student payload) {
    validateStudentPayload(payload);
    Student student  = new Student();
    student.setFirstName(payload.getFirstName());
    student.setLastName(payload.getLastName());
    student.setEmail(payload.getEmail());
    student.setBatch(payload.getBatch());
    student.setId(Utility.getNextStudentId());
    return addItem(student);
  }

  @Override
  public Student update(int id, Student payload) {
    if (id <= 0) {
      throw new ValidationException("Student id must be a positive integer.");
    }
    validateStudentPayload(payload);
    Student student  = new Student();
    student.setFirstName(payload.getFirstName());
    student.setLastName(payload.getLastName());
    student.setEmail(payload.getEmail());
    student.setBatch(payload.getBatch());
    student.setId(id);
    return updateItem(id, student);
  }

  @Override
  public List<Student> readAll() {
    return getAllItems();
  }

  @Override
  public Student readById(int id) {
    if (id <= 0) {
      throw new ValidationException("Student id must be a positive integer.");
    }
    for (Student student : readAll()) {
      if (student.getId() == id) {
        return student;
      }
    }
    return null;
  }

  @Override
  public Boolean delete(int id) {
    if (id <= 0) {
      throw new ValidationException("Student id must be a positive integer.");
    }
    return deleteItem(id);
  }

  private void validateStudentPayload(Student payload) {
    if (payload == null) {
      throw new ValidationException("Student payload cannot be null.");
    }
    if (isBlank(payload.getFirstName())) {
      throw new ValidationException("First name cannot be empty.");
    }
    if (isBlank(payload.getLastName())) {
      throw new ValidationException("Last name cannot be empty.");
    }
    if (isBlank(payload.getEmail())) {
      throw new ValidationException("Email cannot be empty.");
    }
    if (isBlank(payload.getBatch())) {
      throw new ValidationException("Batch cannot be empty.");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }
}
