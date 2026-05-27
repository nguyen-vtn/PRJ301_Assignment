package model;

import java.sql.Date;

public class MenuDetail {

    private int menuDetailID;
    private int menuID;
    private Date menuDate;
    private int mealTypeID;
    private String mealTypeName;
    private int dishID;
    private String dishName;

    public MenuDetail() {
    }

    public MenuDetail(int menuDetailID, int menuID, Date menuDate,
            int mealTypeID, String mealTypeName, int dishID, String dishName) {
        this.menuDetailID = menuDetailID;
        this.menuID = menuID;
        this.menuDate = menuDate;
        this.mealTypeID = mealTypeID;
        this.mealTypeName = mealTypeName;
        this.dishID = dishID;
        this.dishName = dishName;
    }

    public int getMenuDetailID() {
        return menuDetailID;
    }

    public void setMenuDetailID(int menuDetailID) {
        this.menuDetailID = menuDetailID;
    }

    public int getMenuID() {
        return menuID;
    }

    public void setMenuID(int menuID) {
        this.menuID = menuID;
    }

    public Date getMenuDate() {
        return menuDate;
    }

    public void setMenuDate(Date menuDate) {
        this.menuDate = menuDate;
    }

    public int getMealTypeID() {
        return mealTypeID;
    }

    public void setMealTypeID(int mealTypeID) {
        this.mealTypeID = mealTypeID;
    }

    public String getMealTypeName() {
        return mealTypeName;
    }

    public void setMealTypeName(String mealTypeName) {
        this.mealTypeName = mealTypeName;
    }

    public int getDishID() {
        return dishID;
    }

    public void setDishID(int dishID) {
        this.dishID = dishID;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }
}
