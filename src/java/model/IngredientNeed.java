/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

/**
 *
 * @author VuongNguyen
 */

public class IngredientNeed {

    private int ingredientID;
    private String ingredientName;
    private String unit;
    private double quantityInStock;
    private double totalNeeded;
    private double difference;

    public IngredientNeed() {
    }

    public IngredientNeed(int ingredientID, String ingredientName, String unit,
            double quantityInStock, double totalNeeded, double difference) {
        this.ingredientID = ingredientID;
        this.ingredientName = ingredientName;
        this.unit = unit;
        this.quantityInStock = quantityInStock;
        this.totalNeeded = totalNeeded;
        this.difference = difference;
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

    public double getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(double quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public double getTotalNeeded() {
        return totalNeeded;
    }

    public void setTotalNeeded(double totalNeeded) {
        this.totalNeeded = totalNeeded;
    }

    public double getDifference() {
        return difference;
    }

    public void setDifference(double difference) {
        this.difference = difference;
    }
}
