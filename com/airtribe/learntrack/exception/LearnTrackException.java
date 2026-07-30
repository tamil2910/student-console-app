package airtribe.learntrack.exception;

public class LearnTrackException extends RuntimeException {
  public LearnTrackException(String message) {
    super(message);
  }

  public LearnTrackException(String message, Throwable cause) {
    super(message, cause);
  }
}
