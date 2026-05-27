package model;

import java.sql.Date;

public class Menu {

    private int menuID;
    private int levelID;
    private String levelName;
    private Date weekStartDate;
    private Date weekEndDate;
    private int createdBy;
    private String createdByName;
    private boolean status;

    public Menu() {
    }

    public Menu(int menuID, int levelID, String levelName, Date weekStartDate,
            Date weekEndDate, int createdBy, String createdByName, boolean status) {
        this.menuID = menuID;
        this.levelID = levelID;
        this.levelName = levelName;
        this.weekStartDate = weekStartDate;
        this.weekEndDate = weekEndDate;
        this.createdBy = createdBy;
        this.createdByName = createdByName;
        this.status = status;
    }

    public int getMenuID() {
        return menuID;
    }

    public void setMenuID(int menuID) {
        this.menuID = menuID;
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

    public Date getWeekStartDate() {
        return weekStartDate;
    }

    public void setWeekStartDate(Date weekStartDate) {
        this.weekStartDate = weekStartDate;
    }

    public Date getWeekEndDate() {
        return weekEndDate;
    }

    public void setWeekEndDate(Date weekEndDate) {
        this.weekEndDate = weekEndDate;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
