package airtribe.learntrack.service;

import java.util.List;

import airtribe.learntrack.entity.Enrollment;
import airtribe.learntrack.util.Utility;

public class EnrollmentService extends BaseService<Enrollment> implements CrudMethodsInterface<Enrollment> {

  public EnrollmentService() {
    super(new Enrollment());
  }

  @Override
  public Enrollment create(Enrollment payload) {
    Enrollment Enrollment  = new Enrollment();
    Enrollment.setStudentId(payload.getStudentId());
    Enrollment.setCourseId(payload.getCourseId());
    Enrollment.setId(Utility.getNextEnrollmentId());
    return addItem(Enrollment);
  }

  @Override
  public Enrollment update(int id, Enrollment payload) {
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
    return getItemById(id);
  }

  @Override
  public Boolean delete(int id) {
    return deleteItem(id);
  }
}
