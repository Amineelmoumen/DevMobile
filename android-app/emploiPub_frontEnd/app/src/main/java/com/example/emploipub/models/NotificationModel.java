package com.example.emploipub.models;

public class NotificationModel {

    private int id;
    private String title;
    private String message;
    private boolean isRead;

    public NotificationModel(int id, String title, String message, boolean isRead) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.isRead = isRead;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public boolean isRead() { return isRead; }

    public void setRead(boolean read) {
        isRead = read;
    }
}
