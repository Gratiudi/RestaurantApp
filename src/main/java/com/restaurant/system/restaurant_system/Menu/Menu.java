package com.restaurant.system.restaurant_system.Menu;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ItemID;

    private String ItemName;

    private String Category;

    private String MealType;

    private BigDecimal Price;

    // Getters and Setters
    public int getItemID() {
        return ItemID;
    }

    public void setItemID(int ItemID) {
        this.ItemID = ItemID;
    }

    public String getItemName() {
        return ItemName;
    }

    public void setItemName(String ItemName) {
        this.ItemName = ItemName;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }

    public String getMealType() {
        return MealType;
    }

    public void setMealType(String MealType) {
        this.MealType = MealType;
    }

    public BigDecimal getPrice() {
        return Price;
    }

    public void setPrice(BigDecimal Price) {
        this.Price = Price;
    }
}
