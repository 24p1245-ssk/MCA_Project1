package com.taskmanagement.dto;

public class ApiResponse {

    private boolean success;
    private String message;
    private Object data;

    // ✅ Default Constructor (IMPORTANT for Spring / JSON)
    public ApiResponse() {
    }

    // ✅ Constructor 1
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // ✅ Constructor 2
    public ApiResponse(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // ✅ GETTERS

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    // ✅ SETTERS

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(Object data) {
        this.data = data;
    }
}