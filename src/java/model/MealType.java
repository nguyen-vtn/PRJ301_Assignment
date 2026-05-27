package model;

public class MealType {

    private int mealTypeID;
    private String mealTypeName;

    public MealType() {
    }

    public MealType(int mealTypeID, String mealTypeName) {
        this.mealTypeID = mealTypeID;
        this.mealTypeName = mealTypeName;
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
}
