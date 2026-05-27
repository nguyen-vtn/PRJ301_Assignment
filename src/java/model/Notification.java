package model;

import java.sql.Timestamp;

public class Notification {

    private int userNotificationID;
    private int notificationID;
    private String title;
    private String message;
    private String notificationType;
    private int relatedID;
    private Timestamp createdAt;
    private boolean isRead;
    private Timestamp readAt;

    public Notification() {
    }

    public Notification(int userNotificationID, int notificationID, String title,
            String message, String notificationType, int relatedID,
            Timestamp createdAt, boolean isRead, Timestamp readAt) {
        this.userNotificationID = userNotificationID;
        this.notificationID = notificationID;
        this.title = title;
        this.message = message;
        this.notificationType = notificationType;
        this.relatedID = relatedID;
        this.createdAt = createdAt;
        this.isRead = isRead;
        this.readAt = readAt;
    }

    public int getUserNotificationID() {
        return userNotificationID;
    }

    public void setUserNotificationID(int userNotificationID) {
        this.userNotificationID = userNotificationID;
    }

    public int getNotificationID() {
        return notificationID;
    }

    public void setNotificationID(int notificationID) {
        this.notificationID = notificationID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public int getRelatedID() {
        return relatedID;
    }

    public void setRelatedID(int relatedID) {
        this.relatedID = relatedID;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isIsRead() {
        return isRead;
    }

    public void setIsRead(boolean isRead) {
        this.isRead = isRead;
    }

    public Timestamp getReadAt() {
        return readAt;
    }

    public void setReadAt(Timestamp readAt) {
        this.readAt = readAt;
    }
}
