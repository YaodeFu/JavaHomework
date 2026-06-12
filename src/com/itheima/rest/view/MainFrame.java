package com.itheima.rest.view;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;

public class MainFrame extends JFrame {
    private final JTextField userNameField = new JTextField(16);
    private final JPasswordField passwordField = new JPasswordField(16);
    private final JComboBox<String> roleBox = new JComboBox<>(new String[]{"商家", "顾客"});
    private final JButton loginButton = new JButton("登录");
    private final JButton registerButton = new JButton("注册");

    public MainFrame() {
        setTitle("传智餐厅助手 - 用户登录");
        setSize(460, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        buildUi();
        addNewListener();
    }

    private void buildUi() {
        JPanel root = new BackgroundPanel();
        root.setLayout(new BorderLayout());

        JLabel title = new JLabel("传智餐厅助手");
        title.setFont(new Font("Microsoft YaHei", Font.BOLD, 24));
        title.setForeground(new Color(255, 248, 236));
        title.setBorder(BorderFactory.createEmptyBorder(24, 24, 12, 24));
        root.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(true);
        form.setBackground(new Color(255, 248, 236, 220));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(201, 167, 111)),
                BorderFactory.createEmptyBorder(10, 28, 28, 28)
        ));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("用户名"), gbc);
        gbc.gridx = 1;
        form.add(userNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(new JLabel("密  码"), gbc);
        gbc.gridx = 1;
        form.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(new JLabel("角  色"), gbc);
        gbc.gridx = 1;
        form.add(roleBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        form.add(loginButton, gbc);
        gbc.gridx = 1;
        form.add(registerButton, gbc);

        root.add(form, BorderLayout.CENTER);
        setContentPane(root);
    }

    private static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        private BackgroundPanel() {
            File imageFile = new File("image/login_bg.png");
            this.backgroundImage = imageFile.isFile() ? new ImageIcon(imageFile.getPath()).getImage() : null;
            setBackground(new Color(248, 244, 235));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public void addNewListener() {
        loginButton.addActionListener(event -> loginMng());
        registerButton.addActionListener(event ->
                JOptionPane.showMessageDialog(this, "当前项目保留注册按钮入口，未展开注册业务。"));
    }

    public void loginMng() {
    }

    public String getUserNameText() {
        return userNameField.getText().trim();
    }

    public String getPasswordText() {
        return new String(passwordField.getPassword()).trim();
    }

    public String getRoleText() {
        return String.valueOf(roleBox.getSelectedItem());
    }
}
