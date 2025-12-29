package com.example.feedbackapp;

public class Feedback {

    private int id;
    private String studentName;
    private String message;

    public Feedback() {}

    public Feedback(int id, String studentName, String message) {
        this.id = id;
        this.studentName = studentName;
        this.message = message;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
