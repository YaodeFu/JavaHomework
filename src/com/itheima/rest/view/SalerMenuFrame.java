package com.itheima.rest.view;

import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class SalerMenuFrame extends PublicMenuFrame {
    protected final JMenu salerMenu = new JMenu("商家功能");
    protected final JMenuItem foodMngItem = new JMenuItem("菜品管理");
    protected final JMenuItem orderHandleItem = new JMenuItem("接单处理");

    public SalerMenuFrame() {
        salerMenu.add(foodMngItem);
        salerMenu.add(orderHandleItem);
        menuBar.add(salerMenu, 0);
    }
}
