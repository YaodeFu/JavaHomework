package com.itheima.rest.dao;

import com.itheima.rest.domain.Food;
import com.itheima.rest.util.JDBCUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FoodDao {
    private final QueryRunner queryRunner = new QueryRunner(JDBCUtils.getDataSource());

    public Food findFoodByName(String name) {
        String sql = "select food_id, food_name, price, description, status from foods where food_name = ?";
        try {
            return queryRunner.query(sql, new BeanHandler<>(Food.class), name);
        } catch (SQLException ex) {
            throw new RuntimeException("根据菜品名称查询失败", ex);
        }
    }

    public int addFood(Food food) {
        String sql = "insert into foods(food_name, price, description, status) values(?, ?, ?, ?)";
        try {
            return queryRunner.update(sql, food.getFoodName(), food.getPrice(), food.getDescription(), food.getStatus());
        } catch (SQLException ex) {
            throw new RuntimeException("添加菜品失败", ex);
        }
    }

    public int editFood(Food food) {
        String sql = "update foods set food_name = ?, price = ?, description = ?, status = ? where food_id = ?";
        try {
            return queryRunner.update(sql, food.getFoodName(), food.getPrice(), food.getDescription(), food.getStatus(), food.getFoodId());
        } catch (SQLException ex) {
            throw new RuntimeException("编辑菜品失败", ex);
        }
    }

    public List<Food> findFoods(String condition) {
        String baseSql = "select food_id, food_name, price, description, status from foods where 1 = 1";
        List<Object> params = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder(baseSql);

        if (condition != null && !condition.isBlank()) {
            String[] items = condition.split(";");
            for (String item : items) {
                if (item.startsWith("name=")) {
                    String value = item.substring("name=".length()).trim();
                    if (!value.isEmpty()) {
                        sqlBuilder.append(" and food_name like ?");
                        params.add("%" + value + "%");
                    }
                }
                if (item.startsWith("status=")) {
                    String value = item.substring("status=".length()).trim();
                    if (!value.isEmpty() && !"全部".equals(value)) {
                        sqlBuilder.append(" and status = ?");
                        params.add(value);
                    }
                }
            }
        }

        try {
            return queryRunner.query(sqlBuilder.toString(), new BeanListHandler<>(Food.class), params.toArray());
        } catch (SQLException ex) {
            throw new RuntimeException("查询菜品失败", ex);
        }
    }
}
