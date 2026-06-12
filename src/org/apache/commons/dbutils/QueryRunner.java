package org.apache.commons.dbutils;

import com.itheima.rest.domain.Food;
import com.itheima.rest.domain.User;
import com.itheima.rest.util.MemoryDataSource;
import com.itheima.rest.util.MemoryDatabase;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class QueryRunner {
    private final DataSource dataSource;

    public QueryRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public <T> T query(String sql, ResultSetHandler<T> handler, Object... params) throws SQLException {
        ensureMemorySource();
        String normalized = sql.toLowerCase(Locale.ROOT);
        if (normalized.contains("from users")) {
            return handler.handle(queryUsers(params));
        }
        if (normalized.contains("from foods")) {
            return handler.handle(queryFoods(normalized, params));
        }
        throw new SQLException("Unsupported demo query: " + sql);
    }

    public int update(String sql, Object... params) throws SQLException {
        ensureMemorySource();
        String normalized = sql.toLowerCase(Locale.ROOT);
        if (normalized.startsWith("insert into foods")) {
            Food food = new Food(
                    MemoryDatabase.nextFoodId(),
                    String.valueOf(params[0]),
                    Double.parseDouble(String.valueOf(params[1])),
                    String.valueOf(params[2]),
                    String.valueOf(params[3])
            );
            MemoryDatabase.foods().add(food);
            return 1;
        }
        if (normalized.startsWith("update foods")) {
            Integer foodId = Integer.parseInt(String.valueOf(params[4]));
            for (Food food : MemoryDatabase.foods()) {
                if (food.getFoodId().equals(foodId)) {
                    food.setFoodName(String.valueOf(params[0]));
                    food.setPrice(Double.parseDouble(String.valueOf(params[1])));
                    food.setDescription(String.valueOf(params[2]));
                    food.setStatus(String.valueOf(params[3]));
                    return 1;
                }
            }
            return 0;
        }
        throw new SQLException("Unsupported demo update: " + sql);
    }

    private void ensureMemorySource() throws SQLException {
        if (!(dataSource instanceof MemoryDataSource)) {
            throw new SQLException("Only the bundled demo datasource is supported in this project.");
        }
    }

    private List<Map<String, Object>> queryUsers(Object... params) {
        String userName = String.valueOf(params[0]);
        String password = String.valueOf(params[1]);
        String role = String.valueOf(params[2]);
        List<Map<String, Object>> rows = new ArrayList<>();
        for (User user : MemoryDatabase.users()) {
            if (user.getUserName().equals(userName)
                    && user.getPassword().equals(password)
                    && user.getRole().equals(role)) {
                rows.add(userRow(user));
            }
        }
        return rows;
    }

    private List<Map<String, Object>> queryFoods(String normalized, Object... params) {
        List<Food> matched = new ArrayList<>();
        for (Food food : MemoryDatabase.foods()) {
            matched.add(copyFood(food));
        }

        if (normalized.contains("where food_name = ?")) {
            String foodName = String.valueOf(params[0]);
            matched.removeIf(food -> !food.getFoodName().equals(foodName));
        } else {
            int index = 0;
            if (normalized.contains("food_name like ?")) {
                String keyword = String.valueOf(params[index++]).replace("%", "");
                matched.removeIf(food -> !food.getFoodName().contains(keyword));
            }
            if (normalized.contains("status = ?")) {
                String status = String.valueOf(params[index]);
                matched.removeIf(food -> !food.getStatus().equals(status));
            }
        }

        matched.sort(Comparator.comparing(Food::getFoodId));
        List<Map<String, Object>> rows = new ArrayList<>();
        for (Food food : matched) {
            rows.add(foodRow(food));
        }
        return rows;
    }

    private Map<String, Object> userRow(User user) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("user_id", user.getUserId());
        row.put("user_name", user.getUserName());
        row.put("password", user.getPassword());
        row.put("role", user.getRole());
        row.put("phone", user.getPhone());
        row.put("address", user.getAddress());
        return row;
    }

    private Map<String, Object> foodRow(Food food) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("food_id", food.getFoodId());
        row.put("food_name", food.getFoodName());
        row.put("price", food.getPrice());
        row.put("description", food.getDescription());
        row.put("status", food.getStatus());
        return row;
    }

    private Food copyFood(Food source) {
        return new Food(source.getFoodId(), source.getFoodName(), source.getPrice(), source.getDescription(), source.getStatus());
    }
}
