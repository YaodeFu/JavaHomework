package com.itheima.rest.view;

import com.itheima.rest.domain.Food;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

public class FoodMngFrame extends SalerMenuFrame {
    private final JTextField queryNameField = new JTextField(12);
    private final JComboBox<String> queryStatusBox = new JComboBox<>(new String[]{"已上架", "已下架", "全部"});
    private final JButton queryButton = new JButton("查询");

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"菜品编号", "菜品名称", "价格", "描述", "状态"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable foodTable = new JTable(tableModel);

    private final JTextField foodIdField = new JTextField(8);
    private final JTextField foodNameField = new JTextField(12);
    private final JTextField priceField = new JTextField(12);
    private final JTextArea descriptionArea = new JTextArea(4, 18);
    private final JComboBox<String> editStatusBox = new JComboBox<>(new String[]{"已上架", "已下架"});
    private final JButton addButton = new JButton("添加");
    private final JButton editButton = new JButton("修改");

    public FoodMngFrame() {
        setTitle("传智餐厅助手 - 菜品管理");
        setSize(920, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        buildUi();
        addNewListener();
    }

    private void buildUi() {
        JPanel root = new JPanel(new BorderLayout(0, 16));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        root.setBackground(new Color(247, 242, 232));
        root.add(buildQueryPanel(), BorderLayout.NORTH);
        root.add(buildTablePanel(), BorderLayout.CENTER);
        root.add(buildEditPanel(), BorderLayout.SOUTH);
        setContentPane(root);
    }

    private JPanel buildQueryPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("查询面板"));
        panel.add(new JLabel("菜品名称"));
        panel.add(queryNameField);
        panel.add(new JLabel("菜品状态"));
        panel.add(queryStatusBox);
        panel.add(queryButton);
        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("信息展示面板"));
        foodTable.setRowHeight(28);
        foodTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        foodTable.getTableHeader().setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        panel.add(new JScrollPane(foodTable), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildEditPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("添加/编辑面板"));

        foodIdField.setEditable(false);
        descriptionArea.setLineWrap(true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("菜品编号"), gbc);
        gbc.gridx = 1;
        panel.add(foodIdField, gbc);
        gbc.gridx = 2;
        panel.add(new JLabel("菜品名称"), gbc);
        gbc.gridx = 3;
        panel.add(foodNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("价  格"), gbc);
        gbc.gridx = 1;
        panel.add(priceField, gbc);
        gbc.gridx = 2;
        panel.add(new JLabel("菜品状态"), gbc);
        gbc.gridx = 3;
        panel.add(editStatusBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("描  述"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(descriptionArea), gbc);

        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(addButton, gbc);
        gbc.gridx = 3;
        panel.add(editButton, gbc);
        return panel;
    }

    public void addNewListener() {
        queryButton.addActionListener(event -> findFoods());
        addButton.addActionListener(event -> addFood());
        editButton.addActionListener(event -> editFood());
        foodMngItem.addActionListener(event -> findFoods());
        orderHandleItem.addActionListener(event -> JOptionPane.showMessageDialog(this, "接单处理菜单已预留。"));
        foodTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                fillFormBySelection();
            }
        });
    }

    public void findFoods() {
    }

    public void addFood() {
    }

    public void editFood() {
    }

    private void fillFormBySelection() {
        int row = foodTable.getSelectedRow();
        if (row < 0) {
            return;
        }
        foodIdField.setText(String.valueOf(tableModel.getValueAt(row, 0)));
        foodNameField.setText(String.valueOf(tableModel.getValueAt(row, 1)));
        priceField.setText(String.valueOf(tableModel.getValueAt(row, 2)));
        descriptionArea.setText(String.valueOf(tableModel.getValueAt(row, 3)));
        editStatusBox.setSelectedItem(String.valueOf(tableModel.getValueAt(row, 4)));
    }

    public void refreshTable(List<Food> foods) {
        tableModel.setRowCount(0);
        for (Food food : foods) {
            tableModel.addRow(new Object[]{
                    food.getFoodId(),
                    food.getFoodName(),
                    food.getPrice(),
                    food.getDescription(),
                    food.getStatus()
            });
        }
    }

    public String getQueryFoodName() {
        return queryNameField.getText().trim();
    }

    public String getQueryStatus() {
        return String.valueOf(queryStatusBox.getSelectedItem());
    }

    public void clearQueryFields() {
        queryNameField.setText("");
        queryStatusBox.setSelectedItem("已上架");
    }

    public Integer getFoodIdValue() {
        if (foodIdField.getText().trim().isEmpty()) {
            return null;
        }
        return Integer.parseInt(foodIdField.getText().trim());
    }

    public String getFoodNameValue() {
        return foodNameField.getText().trim();
    }

    public String getPriceValue() {
        return priceField.getText().trim();
    }

    public String getDescriptionValue() {
        return descriptionArea.getText().trim();
    }

    public String getEditStatusValue() {
        return String.valueOf(editStatusBox.getSelectedItem());
    }

    public void clearEditFields() {
        foodIdField.setText("");
        foodNameField.setText("");
        priceField.setText("");
        descriptionArea.setText("");
        editStatusBox.setSelectedItem("已上架");
        foodTable.clearSelection();
    }
}
