package airtribe.learntrack.controller;

import java.util.List;

import airtribe.learntrack.entity.Enrollment;
import airtribe.learntrack.service.EnrollmentService;

public class EnrollmentController {

  private final EnrollmentService enrollmentService;
  
  public EnrollmentController(EnrollmentService enrollmentService) {
    this.enrollmentService = enrollmentService;
  }

  public Enrollment createEnrollment(Enrollment enrollment) {
    return this.enrollmentService.create(enrollment);
  }

  public Enrollment updateEnrollment(int id, Enrollment enrollment) {
    return this.enrollmentService.update(id, enrollment);
  }

  public List<Enrollment> enrollmentsList() {
    return this.enrollmentService.readAll();
  }

  public Enrollment getItemById(int id) {
    return this.enrollmentService.readById(id);
  }

  public Boolean deleteEnrollment(int id) {
    return this.enrollmentService.delete(id);
  }
}
