package com.itheima.rest.app;

import com.itheima.rest.controller.MainController;

import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainController().setVisible(true));
    }
}
