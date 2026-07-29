package airtribe.learntrack.service;

import java.util.List;

import airtribe.learntrack.entity.Student;
import airtribe.learntrack.util.Utility;

public class StudentService extends BaseService<Student> implements CrudMethodsInterface<Student> {

  public StudentService() {
    super(new Student());
  }

  @Override
  public Student create(Student payload) {
    // Implementation here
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
    // Implementation here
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
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'readById'");
  }

  @Override
  public Boolean delete(int id) {
    return deleteItem(id);
  }
}
