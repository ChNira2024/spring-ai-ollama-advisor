package com.ollama.advisor.exception;

public class UnsafeInputException extends RuntimeException {
    public UnsafeInputException(String message) {
        super(message);
    }
}
