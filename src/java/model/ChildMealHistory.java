package model;

import java.sql.Date;

public class ChildMealHistory {

    private int studentID;
    private String studentName;
    private String className;
    private Date mealDate;
    private String mealTypeName;
    private String dishName;
    private String attendanceStatus;
    private boolean isCharged;
    private String note;

    public ChildMealHistory() {
    }

    public ChildMealHistory(int studentID, String studentName, String className,
            Date mealDate, String mealTypeName, String dishName,
            String attendanceStatus, boolean isCharged, String note) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.className = className;
        this.mealDate = mealDate;
        this.mealTypeName = mealTypeName;
        this.dishName = dishName;
        this.attendanceStatus = attendanceStatus;
        this.isCharged = isCharged;
        this.note = note;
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

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Date getMealDate() {
        return mealDate;
    }

    public void setMealDate(Date mealDate) {
        this.mealDate = mealDate;
    }

    public String getMealTypeName() {
        return mealTypeName;
    }

    public void setMealTypeName(String mealTypeName) {
        this.mealTypeName = mealTypeName;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(String attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    public boolean isIsCharged() {
        return isCharged;
    }

    public void setIsCharged(boolean isCharged) {
        this.isCharged = isCharged;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

}
