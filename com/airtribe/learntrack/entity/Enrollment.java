package airtribe.learntrack.entity;

import java.util.Date;

public class Enrollment extends BaseModel {
  private int studentId;
  private int courseId;
  private Date enrollmentDate;
  private EnrollmentStatus status;

  public enum EnrollmentStatus {
    ACTIVE,
    COMPLETED,
    CANCELLED
  }

  public Enrollment() {}

  public Enrollment(int studentId, int courseId, Date enrollmentDate, EnrollmentStatus status) {
    this.studentId = studentId;
    this.courseId = courseId;
    this.enrollmentDate = enrollmentDate;
    this.status = status;
  }

  public int getId() {
    return super.getId();
  }

  public int getStudentId() {
    return studentId;
  }

  public int getCourseId() {
    return courseId;
  }

  public Date getEnrollmentDate() {
    return enrollmentDate;
  }

  public EnrollmentStatus getStatus() {
    return status;
  }


  public void setStudentId(int studentId) {
    this.studentId = studentId;
  }

  public void setCourseId(int courseId) {
    this.courseId = courseId;
  }

  public void setEnrollmentDate(Date enrollmentDate) {
    this.enrollmentDate = enrollmentDate;
  }

  public void setStatus(EnrollmentStatus status) {
    this.status = status;
  }
}
