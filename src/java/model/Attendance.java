package model;

import java.sql.Date;
import java.sql.Timestamp;

public class Attendance {

    private int attendanceID;
    private int studentID;
    private String studentName;
    private Date attendanceDate;
    private String status;
    private int reportedBy;
    private String reportedByName;
    private Timestamp reportedTime;
    private boolean isCharged;
    private String notificationStatus;
    private String note;

    public Attendance() {
    }

    public Attendance(int attendanceID, int studentID, String studentName,
            Date attendanceDate, String status, int reportedBy, String reportedByName,
            Timestamp reportedTime, boolean isCharged, String notificationStatus, String note) {
        this.attendanceID = attendanceID;
        this.studentID = studentID;
        this.studentName = studentName;
        this.attendanceDate = attendanceDate;
        this.status = status;
        this.reportedBy = reportedBy;
        this.reportedByName = reportedByName;
        this.reportedTime = reportedTime;
        this.isCharged = isCharged;
        this.notificationStatus = notificationStatus;
        this.note = note;
    }

    public int getAttendanceID() {
        return attendanceID;
    }

    public void setAttendanceID(int attendanceID) {
        this.attendanceID = attendanceID;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Date getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(Date attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(int reportedBy) {
        this.reportedBy = reportedBy;
    }

    public String getReportedByName() {
        return reportedByName;
    }

    public void setReportedByName(String reportedByName) {
        this.reportedByName = reportedByName;
    }

    public Timestamp getReportedTime() {
        return reportedTime;
    }

    public void setReportedTime(Timestamp reportedTime) {
        this.reportedTime = reportedTime;
    }

    public boolean isIsCharged() {
        return isCharged;
    }

    public void setIsCharged(boolean isCharged) {
        this.isCharged = isCharged;
    }

    public String getNotificationStatus() {
        return notificationStatus;
    }

    public void setNotificationStatus(String notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

}
