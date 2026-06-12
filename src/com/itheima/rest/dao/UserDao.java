package com.itheima.rest.dao;

import com.itheima.rest.domain.User;
import com.itheima.rest.util.JDBCUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import java.sql.SQLException;

public class UserDao {
    private final QueryRunner queryRunner = new QueryRunner(JDBCUtils.getDataSource());

    public User login(String name, String pwd, String role) {
        String sql = "select user_id, user_name, password, role, phone, address "
                + "from users where user_name = ? and password = ? and role = ?";
        try {
            return queryRunner.query(sql, new BeanHandler<>(User.class), name, pwd, role);
        } catch (SQLException ex) {
            throw new RuntimeException("查询用户信息失败", ex);
        }
    }
}
