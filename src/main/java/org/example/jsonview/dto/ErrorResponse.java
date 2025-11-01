package org.example.jsonview.dto;


public class ErrorResponse {

    private String message;
    private Integer code;
    private String detail;

    public ErrorResponse(String notFound, String message, int value) {}

    public ErrorResponse(String message) {
        this.message = message;
    }

    public ErrorResponse(String message, Integer code) {
        this.message = message;
        this.code = code;
    }

    public ErrorResponse(String message, Integer code, String detail) {
        this.message = message;
        this.code = code;
        this.detail = detail;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}
