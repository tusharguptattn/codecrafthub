package com.codecrafthub.exception;

public class InvalidCourseException extends RuntimeException {

  public InvalidCourseException(String message) {
    super(message);
  }
}