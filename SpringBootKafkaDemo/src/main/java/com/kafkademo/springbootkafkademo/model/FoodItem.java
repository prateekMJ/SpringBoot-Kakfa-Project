package com.kafkademo.springbootkafkademo.model;

public class FoodItem {

    private String foodName;
    private String foodCategory;
    private String foodTaste;

    public FoodItem() {
    }

    public FoodItem(String foodName, String foodCategory, String foodTaste) {
        this.foodName = foodName;
        this.foodCategory = foodCategory;
        this.foodTaste = foodTaste;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getFoodCategory() {
        return foodCategory;
    }

    public void setFoodCategory(String foodCategory) {
        this.foodCategory = foodCategory;
    }

    public String getFoodTaste() {
        return foodTaste;
    }

    public void setFoodTaste(String foodTaste) {
        this.foodTaste = foodTaste;
    }

    @Override
    public String toString() {
        return "FoodItem{" +
                "foodName='" + foodName + '\'' +
                ", foodCategory='" + foodCategory + '\'' +
                ", foodTaste='" + foodTaste + '\'' +
                '}';
    }
}
