package airtribe.learntrack.exception;

public class InvalidInputException extends LearnTrackException {
  public InvalidInputException(String message) {
    super(message);
  }

  public InvalidInputException(String message, Throwable cause) {
    super(message, cause);
  }
}
