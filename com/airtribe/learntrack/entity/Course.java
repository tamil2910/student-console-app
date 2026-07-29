package airtribe.learntrack.entity;

public class Course extends BaseModel {
  private String courseName;
  private String description;
  private String durationInWeeks;
  private Boolean active = true;

  public Course() {}
  public Course(String courseName, String description, String durationInWeeks, Boolean active) {
    this.courseName = courseName;
    this.description = description;
    this.durationInWeeks = durationInWeeks;
    this.active = active;
  }

  public int getId() {
    return super.getId();
  }

  public String getCourseName() {
    return courseName;
  }

  public String getDescription() {
    return description;
  }

  public String getDurationInWeeks() {
    return durationInWeeks;
  }

  public Boolean isActive() {
    return active;
  }

  public void setCourseName(String courseName) {
    this.courseName = courseName;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setDurationInWeeks(String durationInWeeks) {
    this.durationInWeeks = durationInWeeks;
  }

  public void setActive(Boolean active) {
    this.active = active;
  }
}
