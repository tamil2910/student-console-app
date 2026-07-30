package airtribe.learntrack.service;

import java.util.List;

import airtribe.learntrack.entity.Enrollment;
import airtribe.learntrack.exception.ValidationException;
import airtribe.learntrack.util.Utility;

public class EnrollmentService extends BaseService<Enrollment> implements CrudMethodsInterface<Enrollment> {

  public EnrollmentService() {
    super(new Enrollment());
  }

  @Override
  public Enrollment create(Enrollment payload) {
    validateEnrollmentPayload(payload);
    Enrollment Enrollment  = new Enrollment();
    Enrollment.setStudentId(payload.getStudentId());
    Enrollment.setCourseId(payload.getCourseId());
    Enrollment.setEnrollmentDate(payload.getEnrollmentDate());
    Enrollment.setStatus(payload.getStatus());
    Enrollment.setId(Utility.getNextEnrollmentId());
    return addItem(Enrollment);
  }

  @Override
  public Enrollment update(int id, Enrollment payload) {
    if (id <= 0) {
      throw new ValidationException("Enrollment id must be a positive integer.");
    }
    validateEnrollmentPayload(payload);
    Enrollment Enrollment  = new Enrollment(payload.getStudentId(), payload.getCourseId(), payload.getEnrollmentDate(), payload.getStatus());
    Enrollment.setId(id);
    return updateItem(id, Enrollment);
  }

  @Override
  public List<Enrollment> readAll() {
    return getAllItems();
  }

  @Override
  public Enrollment readById(int id) {
    if (id <= 0) {
      throw new ValidationException("Enrollment id must be a positive integer.");
    }
    for (Enrollment enrollment : readAll()) {
      if (enrollment.getId() == id) {
        return enrollment;
      }
    }
    return null;
  }

  @Override
  public Boolean delete(int id) {
    if (id <= 0) {
      throw new ValidationException("Enrollment id must be a positive integer.");
    }
    return deleteItem(id);
  }

  private void validateEnrollmentPayload(Enrollment payload) {
    if (payload == null) {
      throw new ValidationException("Enrollment payload cannot be null.");
    }
    if (payload.getStudentId() <= 0) {
      throw new ValidationException("Student id must be a positive integer.");
    }
    if (payload.getCourseId() <= 0) {
      throw new ValidationException("Course id must be a positive integer.");
    }
    if (payload.getEnrollmentDate() == null) {
      throw new ValidationException("Enrollment date is required.");
    }
    if (payload.getStatus() == null) {
      throw new ValidationException("Enrollment status is required.");
    }
  }
}
