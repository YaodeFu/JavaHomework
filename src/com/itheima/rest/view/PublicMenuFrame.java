package com.itheima.rest.view;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class PublicMenuFrame extends JFrame {
    protected final JMenuBar menuBar = new JMenuBar();
    protected final JMenu orderMenu = new JMenu("订单管理");
    protected final JMenu infoMenu = new JMenu("信息管理");
    protected final JMenu loginMenu = new JMenu("登录管理");
    protected final JMenuItem orderListItem = new JMenuItem("订单列表");
    protected final JMenuItem personalInfoItem = new JMenuItem("个人信息");
    protected final JMenuItem logoutItem = new JMenuItem("注销");

    public PublicMenuFrame() {
        buildPublicMenu();
    }

    private void buildPublicMenu() {
        orderMenu.add(orderListItem);
        infoMenu.add(personalInfoItem);
        loginMenu.add(logoutItem);

        orderListItem.addActionListener(event -> JOptionPane.showMessageDialog(this, "订单管理菜单已预留。"));
        personalInfoItem.addActionListener(event -> JOptionPane.showMessageDialog(this, "信息管理菜单已预留。"));
        logoutItem.addActionListener(event -> {
            JOptionPane.showMessageDialog(this, "已注销登录。");
            dispose();
            new com.itheima.rest.controller.MainController().setVisible(true);
        });

        menuBar.add(orderMenu);
        menuBar.add(infoMenu);
        menuBar.add(loginMenu);
        setJMenuBar(menuBar);
    }
}
