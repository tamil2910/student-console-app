package airtribe.learntrack.entity;

public class Student extends BaseModel {
  private String firstName;
  private String lastName;
  private String email;
  private String batch;
  private boolean active = true;

  public Student() {}

  public Student(String firstName, String lastName, String email, String batch) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.batch = batch;
  }

  public int getId() {
    return super.getId();
  }
  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getEmail() {
    return email;
  }

  public String getBatch() {
    return batch;
  }

  public boolean isActive() {
    return active;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public void setId(int id) {
    super.setId(id);
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setBatch(String batch) {
    this.batch = batch;
  }

  public void setActive(boolean active) {
    this.active = active;
  }
}
