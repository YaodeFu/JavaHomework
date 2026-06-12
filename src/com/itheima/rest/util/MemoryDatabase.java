package com.itheima.rest.util;

import com.itheima.rest.domain.Food;
import com.itheima.rest.domain.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class MemoryDatabase {
    private static final List<User> USERS = new ArrayList<>();
    private static final List<Food> FOODS = new ArrayList<>();
    private static final AtomicInteger FOOD_ID = new AtomicInteger(1000);

    static {
        USERS.add(new User(1, "lisi", "123456", "商家"));
        USERS.add(new User(2, "zhangsan", "123456", "顾客"));

        FOODS.add(new Food(FOOD_ID.incrementAndGet(), "辣子鸡", 48.0, "招牌川味菜", "已上架"));
        FOODS.add(new Food(FOOD_ID.incrementAndGet(), "大虾", 88.0, "蒜蓉鲜香", "已上架"));
        FOODS.add(new Food(FOOD_ID.incrementAndGet(), "宫保鸡丁", 36.0, "微辣下饭", "已上架"));
        FOODS.add(new Food(FOOD_ID.incrementAndGet(), "酸梅汤", 12.0, "冰镇饮品", "已下架"));
    }

    private MemoryDatabase() {
    }

    public static List<User> users() {
        return Collections.unmodifiableList(USERS);
    }

    public static List<Food> foods() {
        return FOODS;
    }

    public static int nextFoodId() {
        return FOOD_ID.incrementAndGet();
    }
}
