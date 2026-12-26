
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class FlowerForm extends JPanel {

    private JTextField idField, nameField, priceField, stockField;
    private JTable table;
    private DefaultTableModel model;

    private final Color pink = new Color(230, 170, 185);
    private final Color cream = new Color(255, 249, 245);
    private final Color dark = new Color(85, 65, 70);
    private final Color white = Color.WHITE;

    public FlowerForm() {

        setLayout(new BorderLayout(15, 15));
        setBackground(cream);
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JLabel heading = new JLabel("Flower Management", SwingConstants.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 26));
        heading.setForeground(dark);

        JLabel subtitle = new JLabel(
            "Manage your flower collection and stock",
            SwingConstants.CENTER
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        titlePanel.setBackground(cream);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        add(titlePanel, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(white);
        form.setPreferredSize(new Dimension(620, 245));
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(240, 220, 225)),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));

        idField = createField();
        nameField = createField();
        priceField = createField();
        stockField = createField();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addField(form, gbc, 0, "Flower ID", idField);
        addField(form, gbc, 1, "Flower Name", nameField);
        addField(form, gbc, 2, "Price", priceField);
        addField(form, gbc, 3, "Available Stock", stockField);

        JButton add = createButton("Add Flower");
        JButton update = createButton("Update");
        JButton delete = createButton("Delete");
        JButton clear = createButton("Clear");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttons.setBackground(white);

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        form.add(buttons, gbc);

        JPanel formWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formWrapper.setBackground(cream);
        formWrapper.add(form);

        model = new DefaultTableModel(
            new String[]{"Flower ID", "Flower Name", "Price", "Stock"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setForeground(dark);
        table.setBackground(white);
        table.setGridColor(new Color(245, 230, 233));
        table.setSelectionBackground(new Color(250, 220, 228));
        table.setSelectionForeground(dark);
        table.setShowVerticalLines(false);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(pink);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("SansSerif", Font.BOLD, 13));
        tableHeader.setPreferredSize(new Dimension(100, 36));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(240, 220, 225)
        ));

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setBackground(cream);
        center.add(formWrapper, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        add.addActionListener(e -> addFlower());
        update.addActionListener(e -> updateFlower());
        delete.addActionListener(e -> deleteFlower());
        clear.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {

                int row = table.getSelectedRow();

                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                priceField.setText(model.getValueAt(row, 2).toString());
                stockField.setText(model.getValueAt(row, 3).toString());

                idField.setEditable(false);
            }
        });

        refreshTable();
    }

    private JTextField createField() {

        JTextField field = new JTextField(20);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(230, 32));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 205, 213)),
            BorderFactory.createEmptyBorder(5, 9, 5, 9)
        ));

        return field;
    }

    private void addField(JPanel panel, GridBagConstraints gbc,
                          int row, String text, JTextField field) {

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(dark);

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0;

        panel.add(field, gbc);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(dark);
        button.setBackground(new Color(250, 225, 232));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(pink),
            BorderFactory.createEmptyBorder(7, 14, 7, 14)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void addFlower() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Enter Flower ID and Name.");
            return;
        }

        for (Flower f : DataManager.flowers) {

            if (f.getFlowerId().equals(id)) {
                JOptionPane.showMessageDialog(this,
                    "Flower ID already exists.");
                return;
            }
        }

        try {

            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());

            if (price < 0 || stock < 0) {
                JOptionPane.showMessageDialog(this,
                    "Price and stock cannot be negative.");
                return;
            }

            DataManager.flowers.add(
                new Flower(id, name, price, stock)
            );

            DataManager.saveFlowers();

            refreshTable();
            clearFields();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter valid price and stock.");
        }
    }

    private void updateFlower() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a flower.");
            return;
        }

        try {

            String id = model.getValueAt(row, 0).toString();
            String name = nameField.getText().trim();

            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());

            if (name.isEmpty() || price < 0 || stock < 0) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid flower information.");
                return;
            }

            for (int i = 0; i < DataManager.flowers.size(); i++) {

                Flower f = DataManager.flowers.get(i);

                if (f.getFlowerId().equals(id)) {

                    DataManager.flowers.set(i,
                        new Flower(id, name, price, stock));

                    break;
                }
            }

            DataManager.saveFlowers();

            refreshTable();
            clearFields();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter valid price and stock.");
        }
    }

    private void deleteFlower() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a flower.");
            return;
        }

        String id = model.getValueAt(row, 0).toString();

        boolean used = DataManager.orders.stream()
            .anyMatch(o -> o.getFlowerId().equals(id));

        if (used) {
            JOptionPane.showMessageDialog(this,
                "This flower has an order. Delete the order first.");
            return;
        }

        DataManager.flowers.removeIf(
            f -> f.getFlowerId().equals(id)
        );

        DataManager.saveFlowers();

        refreshTable();
        clearFields();
    }

    private void refreshTable() {

        model.setRowCount(0);

        for (Flower f : DataManager.flowers) {

            model.addRow(new Object[]{
                f.getFlowerId(),
                f.getFlowerName(),
                f.getPrice(),
                f.getStock()
            });
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        priceField.setText("");
        stockField.setText("");

        idField.setEditable(true);
        table.clearSelection();
    }
}
