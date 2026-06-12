package com.itheima.rest.domain;

public class Food {
    private Integer foodId;
    private String foodName;
    private Double price;
    private String description;
    private String status;

    public Food() {
    }

    public Food(Integer foodId, String foodName, Double price, String description, String status) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.price = price;
        this.description = description;
        this.status = status;
    }

    public Integer getFoodId() {
        return foodId;
    }

    public void setFoodId(Integer foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
