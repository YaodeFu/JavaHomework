package com.itheima.rest.controller;

import com.itheima.rest.dao.UserDao;
import com.itheima.rest.domain.User;
import com.itheima.rest.view.MainFrame;

import javax.swing.JOptionPane;

public class MainController extends MainFrame {
    private final UserDao userDao = new UserDao();

    @Override
    public void loginMng() {
        String userName = getUserNameText();
        String password = getPasswordText();
        String role = getRoleText();

        if (userName.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "用户名和密码不能为空。");
            return;
        }

        User user = userDao.login(userName, password, role);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "登录失败：用户名、密码或角色不匹配。");
            return;
        }

        JOptionPane.showMessageDialog(this, "登录成功，欢迎" + role + user.getUserName() + "。");
        setVisible(false);
        if ("商家".equals(role)) {
            new FoodMngController().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "顾客登录成功，当前项目重点实现商家菜品管理功能。");
            setVisible(true);
        }
    }
}
