package com.sau.cr.dto;

public class Reservation {
    private int id;
    private int studentId;
    private int computerId;
    private String date;
    private int duration;

    public Reservation() {
    }

    public Reservation(int id, int studentId, int computerId, String date, int duration) {
        this.id = id;
        this.studentId = studentId;
        this.computerId = computerId;
        this.date = date;
        this.duration = duration;
    }

    // Getter ve Setter metotları
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getComputerId() { return computerId; }
    public void setComputerId(int computerId) { this.computerId = computerId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
}