package com.cosium.code.format;

/**
 * @author Réda Housni Alaoui
 */
public class MavenGitCodeFormatException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  public MavenGitCodeFormatException(Throwable cause) {
    super(cause);
  }

  public MavenGitCodeFormatException(String message, Throwable cause) {
    super(message, cause);
  }

  public MavenGitCodeFormatException(String message) {
    super(message);
  }
}
