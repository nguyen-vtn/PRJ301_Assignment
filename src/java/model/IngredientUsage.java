package model;

import java.sql.Date;

public class IngredientUsage {

    private int usageID;
    private Date usageDate;
    private int ingredientID;
    private String ingredientName;
    private String unit;
    private double quantityUsed;
    private String note;
    private int createdBy;
    private String createdByName;

    public IngredientUsage() {
    }

    public IngredientUsage(int usageID, Date usageDate, int ingredientID,
            String ingredientName, String unit, double quantityUsed,
            String note, int createdBy, String createdByName) {
        this.usageID = usageID;
        this.usageDate = usageDate;
        this.ingredientID = ingredientID;
        this.ingredientName = ingredientName;
        this.unit = unit;
        this.quantityUsed = quantityUsed;
        this.note = note;
        this.createdBy = createdBy;
        this.createdByName = createdByName;
    }

    public int getUsageID() {
        return usageID;
    }

    public void setUsageID(int usageID) {
        this.usageID = usageID;
    }

    public Date getUsageDate() {
        return usageDate;
    }

    public void setUsageDate(Date usageDate) {
        this.usageDate = usageDate;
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

    public double getQuantityUsed() {
        return quantityUsed;
    }

    public void setQuantityUsed(double quantityUsed) {
        this.quantityUsed = quantityUsed;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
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
}
