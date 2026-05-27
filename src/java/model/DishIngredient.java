/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

/**
 *
 * @author VuongNguyen
 */

public class DishIngredient {

    private int dishIngredientID;
    private int dishID;
    private String dishName;
    private int ingredientID;
    private String ingredientName;
    private String unit;
    private double quantityPerStudent;

    public DishIngredient() {
    }

    public DishIngredient(int dishIngredientID, int dishID, String dishName,
            int ingredientID, String ingredientName, String unit, double quantityPerStudent) {
        this.dishIngredientID = dishIngredientID;
        this.dishID = dishID;
        this.dishName = dishName;
        this.ingredientID = ingredientID;
        this.ingredientName = ingredientName;
        this.unit = unit;
        this.quantityPerStudent = quantityPerStudent;
    }

    public int getDishIngredientID() {
        return dishIngredientID;
    }

    public void setDishIngredientID(int dishIngredientID) {
        this.dishIngredientID = dishIngredientID;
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

    public int getIngredientID() {
        return ingredientID;
    }

    public void setIngredientID(int ingredientID) {
        this.ingredientID = ingredientID;
    }

    public String getIngredientName() {
        return ingredientName;
    }

    public void setIngredientName(String ingredientName) {
        this.ingredientName = ingredientName;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getQuantityPerStudent() {
        return quantityPerStudent;
    }

    public void setQuantityPerStudent(double quantityPerStudent) {
        this.quantityPerStudent = quantityPerStudent;
    }
}