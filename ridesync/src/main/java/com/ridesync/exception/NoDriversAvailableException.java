package com.ridesync.exception;
public class NoDriversAvailableException extends Exception {
    public NoDriversAvailableException(String message) { super(message); }
    public NoDriversAvailableException(String message, Throwable cause) { super(message, cause); }
}
