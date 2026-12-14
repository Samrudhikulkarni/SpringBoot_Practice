package com.example.springjdbc.springJDBCProj.model;

import org.springframework.stereotype.Component;

@Component
public class FoodItem {

    private int foodItemId;
    private String foodItemName;
    private String type;

    public int getFoodItemId() {
        return foodItemId;
    }

    public void setFoodItemId(int foodItemId) {
        this.foodItemId = foodItemId;
    }

    public String getFoodItemName() {
        return foodItemName;
    }

    public void setFoodItemName(String foodItemName) {
        this.foodItemName = foodItemName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "FoodItem{" +
                "foodItemId=" + foodItemId +
                ", foodItemName='" + foodItemName + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
