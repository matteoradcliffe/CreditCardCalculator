package com.carlcard.simulator.io;

/**
 * Exception thrown when a transaction CSV file has an invalid format.
 * 
 * This exception encapsulates details about the offending line and field
 * to aid in debugging and user feedback.
 */

public class CsvFormatException extends Exception {

    public CsvFormatException(String message) {
        super(message);
    }

    public CsvFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}