import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class InventorySystem {

    JFrame frame;
    JTextField nameField, quantityField, priceField;
    JTable table;
    DefaultTableModel model;

    public InventorySystem() {
        frame = new JFrame("Inventory Management System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top Panel (Input Fields)
        JPanel panel = new JPanel(new GridLayout(4, 2));

        panel.add(new JLabel("Item Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        panel.add(quantityField);

        panel.add(new JLabel("Price:"));
        priceField = new JTextField();
        panel.add(priceField);

        JButton addBtn = new JButton("Add Item");
        JButton updateBtn = new JButton("Update Item");
        JButton deleteBtn = new JButton("Delete Item");

        panel.add(addBtn);
        panel.add(updateBtn);

        frame.add(panel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel(new String[]{"Name", "Quantity", "Price"}, 0);
        table = new JTable(model);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteBtn);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Button Actions

        // Add
        addBtn.addActionListener(e -> {
            String name = nameField.getText();
            String quantity = quantityField.getText();
            String price = priceField.getText();

            if (name.isEmpty() || quantity.isEmpty() || price.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                return;
            }

            model.addRow(new Object[]{name, quantity, price});
            clearFields();
        });

        // Update
        updateBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow >= 0) {
                model.setValueAt(nameField.getText(), selectedRow, 0);
                model.setValueAt(quantityField.getText(), selectedRow, 1);
                model.setValueAt(priceField.getText(), selectedRow, 2);
            } else {
                JOptionPane.showMessageDialog(frame, "Select a row to update!");
            }
        });

        // Delete
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();

            if (selectedRow >= 0) {
                model.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(frame, "Select a row to delete!");
            }
        });

        // Table click to load data
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                nameField.setText(model.getValueAt(row, 0).toString());
                quantityField.setText(model.getValueAt(row, 1).toString());
                priceField.setText(model.getValueAt(row, 2).toString());
            }
        });

        frame.setVisible(true);
    }

    void clearFields() {
        nameField.setText("");
        quantityField.setText("");
        priceField.setText("");
    }

    public static void main(String[] args) {
        new InventorySystem();
    }
}