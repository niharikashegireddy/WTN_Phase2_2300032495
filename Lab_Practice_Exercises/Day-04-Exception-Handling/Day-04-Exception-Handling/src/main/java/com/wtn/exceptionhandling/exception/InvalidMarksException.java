package com.wtn.exceptionhandling.exception;

public class InvalidMarksException extends RuntimeException {
    public InvalidMarksException(Integer marks) {
        super("Invalid marks: " + marks + ". Marks must be between 0 and 100.");
    }
}
