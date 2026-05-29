/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

/**
 *
 * @author VuongNguyen
 */
public class MealCount {
    private int levelID;
    private String levelName;
    private int totalStudent;
    private int absentNotCharged;
    private int mealCount;

    public MealCount() {
    }

    public MealCount(int levelID, String levelName, int totalStudent, int absentNotCharged, int mealCount) {
        this.levelID = levelID;
        this.levelName = levelName;
        this.totalStudent = totalStudent;
        this.absentNotCharged = absentNotCharged;
        this.mealCount = mealCount;
    }

    public int getLevelID() {
        return levelID;
    }

    public void setLevelID(int levelID) {
        this.levelID = levelID;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public int getTotalStudent() {
        return totalStudent;
    }

    public void setTotalStudent(int totalStudent) {
        this.totalStudent = totalStudent;
    }

    public int getAbsentNotCharged() {
        return absentNotCharged;
    }

    public void setAbsentNotCharged(int absentNotCharged) {
        this.absentNotCharged = absentNotCharged;
    }

    public int getMealCount() {
        return mealCount;
    }

    public void setMealCount(int mealCount) {
        this.mealCount = mealCount;
    }
    
    

}
