package com.itismob.s02.lucas.gian.carlo.mco;

public class Notification {
    private final String title;
    private final String message;
    private final String timeAgo;
    private final boolean isAccepted;

    public Notification(String title, String message, String timeAgo, boolean isAccepted) {
        this.title = title;
        this.message = message;
        this.timeAgo = timeAgo;
        this.isAccepted = isAccepted;
    }

    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getTimeAgo() { return timeAgo; }
    public boolean isAccepted() { return isAccepted; }
}