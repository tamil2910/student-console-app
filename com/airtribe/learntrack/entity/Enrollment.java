package airtribe.learntrack.entity;

import java.util.Date;

public class Enrollment extends BaseModel {
  private Student student;
  private Course course;
  private Date enrollmentDate;
  private EnrollmentStatus status;

  public enum EnrollmentStatus {
    ACTIVE,
    COMPLETED,
    CANCELLED
  }

  public Enrollment() {}

  public Enrollment(Student student, Course course, Date enrollmentDate, EnrollmentStatus status) {
    this.student = student;
    this.course = course;
    this.enrollmentDate = enrollmentDate;
    this.status = status;
  }

  public int getId() {
    return super.getId();
  }

  public Student getStudent() {
    return student;
  }

  public Course getCourse() {
    return course;
  }

  public Date getEnrollmentDate() {
    return enrollmentDate;
  }

  public EnrollmentStatus getStatus() {
    return status;
  }


  public void setStudent(Student student) {
    this.student = student;
  }

  public void setCourse(Course course) {
    this.course = course;
  }

  public void setEnrollmentDate(Date enrollmentDate) {
    this.enrollmentDate = enrollmentDate;
  }

  public void setStatus(EnrollmentStatus status) {
    this.status = status;
  }
}
