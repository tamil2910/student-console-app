package airtribe.learntrack.controller;

import java.util.List;

import airtribe.learntrack.entity.Student;
import airtribe.learntrack.service.StudentService;

public class StudentController {

  private final StudentService studentService;
  
  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  public Student createStudent(Student student) {
    return this.studentService.create(student);
  }

  public Student updateStudent(int id, Student student) {
    return this.studentService.update(id, student);
  }

  public List<Student> studentsList() {
    return this.studentService.readAll();
  }

  public Student getItemById(int id){
    return this.studentService.readById(id);
  }

  public Boolean deleteStudent(int id) {
    return this.studentService.delete(id);
  }
}
