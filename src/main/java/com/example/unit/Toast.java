package com.example.unit;

public class Toast {
    private String message;

    public Toast(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String testMethod() {
        return "Test Method";
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
