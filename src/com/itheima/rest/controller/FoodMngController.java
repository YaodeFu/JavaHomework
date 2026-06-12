package com.itheima.rest.controller;

import com.itheima.rest.dao.FoodDao;
import com.itheima.rest.domain.Food;
import com.itheima.rest.view.FoodMngFrame;

import javax.swing.JOptionPane;
import java.util.List;

public class FoodMngController extends FoodMngFrame {
    private final FoodDao foodDao = new FoodDao();

    public FoodMngController() {
        super();
        findFoods();
    }

    @Override
    public void findFoods() {
        String condition = "name=" + getQueryFoodName() + ";status=" + getQueryStatus();
        List<Food> foods = foodDao.findFoods(condition);
        refreshTable(foods);
        clearQueryFields();
    }

    @Override
    public void addFood() {
        String foodName = getFoodNameValue();
        String priceText = getPriceValue();
        String description = getDescriptionValue();
        String status = getEditStatusValue();

        if (foodName.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "菜品名称和价格不能为空。");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "价格格式不正确。");
            return;
        }

        Food existingFood = foodDao.findFoodByName(foodName);
        if (existingFood != null) {
            JOptionPane.showMessageDialog(this, "添加失败：该菜品名称已存在。");
            return;
        }

        Food food = new Food(null, foodName, price, description, status);
        int rows = foodDao.addFood(food);
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "添加菜品成功。");
            clearEditFields();
            findFoods();
            return;
        }
        JOptionPane.showMessageDialog(this, "添加菜品失败。");
    }

    @Override
    public void editFood() {
        Integer foodId = getFoodIdValue();
        String foodName = getFoodNameValue();
        String priceText = getPriceValue();
        String description = getDescriptionValue();
        String status = getEditStatusValue();

        if (foodId == null) {
            JOptionPane.showMessageDialog(this, "请先在表格中选择一条菜品信息。");
            return;
        }
        if (foodName.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "菜品名称和价格不能为空。");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "价格格式不正确。");
            return;
        }

        Food existingFood = foodDao.findFoodByName(foodName);
        if (existingFood != null && !foodId.equals(existingFood.getFoodId())) {
            JOptionPane.showMessageDialog(this, "修改失败：菜品名称重复。");
            return;
        }

        Food food = new Food(foodId, foodName, price, description, status);
        int rows = foodDao.editFood(food);
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "修改菜品成功。");
            clearEditFields();
            findFoods();
            return;
        }
        JOptionPane.showMessageDialog(this, "修改菜品失败。");
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
    }
}
