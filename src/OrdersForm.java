
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class OrdersForm extends JPanel {

    private JTextField orderIdField, quantityField;
    private JComboBox<String> buyerBox, flowerBox;
    private JSpinner datePicker;
    private JRadioButton pending, confirmed, delivered, cancelled;
    private ButtonGroup statusGroup;
    private JTable table;
    private DefaultTableModel model;
    private JLabel totalOrdersLabel;

    private final Color pink = new Color(230, 170, 185);
    private final Color cream = new Color(255, 249, 245);
    private final Color dark = new Color(85, 65, 70);
    private final Color white = Color.WHITE;

    public OrdersForm() {

        setLayout(new BorderLayout(15, 15));
        setBackground(cream);
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JLabel heading = new JLabel("Order Management", SwingConstants.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 26));
        heading.setForeground(dark);

        JLabel subtitle = new JLabel(
            "Manage customer flower orders",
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
        form.setPreferredSize(new Dimension(650, 330));
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(240, 220, 225)),
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        ));

        orderIdField = createField();
        quantityField = createField();

        buyerBox = new JComboBox<>();
        flowerBox = new JComboBox<>();

        styleCombo(buyerBox);
        styleCombo(flowerBox);

        datePicker = new JSpinner(
            new SpinnerDateModel(
                new java.util.Date(), null, null,
                java.util.Calendar.DAY_OF_MONTH
            )
        );

        datePicker.setEditor(
            new JSpinner.DateEditor(datePicker, "dd-MM-yyyy")
        );
        datePicker.setPreferredSize(new Dimension(230, 32));

        pending = new JRadioButton("Pending");
        confirmed = new JRadioButton("Confirmed");
        delivered = new JRadioButton("Delivered");
        cancelled = new JRadioButton("Cancelled");

        statusGroup = new ButtonGroup();

        statusGroup.add(pending);
        statusGroup.add(confirmed);
        statusGroup.add(delivered);
        statusGroup.add(cancelled);

        pending.setSelected(true);

        JPanel statusPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 2)
        );
        statusPanel.setBackground(white);

        styleRadio(pending);
        styleRadio(confirmed);
        styleRadio(delivered);
        styleRadio(cancelled);

        statusPanel.add(pending);
        statusPanel.add(confirmed);
        statusPanel.add(delivered);
        statusPanel.add(cancelled);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addField(form, gbc, 0, "Order ID", orderIdField);
        addField(form, gbc, 1, "Buyer", buyerBox);
        addField(form, gbc, 2, "Flower", flowerBox);
        addField(form, gbc, 3, "Quantity", quantityField);
        addField(form, gbc, 4, "Order Date", datePicker);
        addField(form, gbc, 5, "Order Status", statusPanel);

        JButton add = createButton("Add Order");
        JButton delete = createButton("Delete Order");
        JButton clear = createButton("Clear");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttons.setBackground(white);

        buttons.add(add);
        buttons.add(delete);
        buttons.add(clear);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        form.add(buttons, gbc);

        JPanel formWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formWrapper.setBackground(cream);
        formWrapper.add(form);

        model = new DefaultTableModel(
            new String[]{
                "Order ID", "Buyer Name", "Flower Name",
                "Quantity", "Date", "Status"
            }, 0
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
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setBackground(pink);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("SansSerif", Font.BOLD, 13));
        tableHeader.setPreferredSize(new Dimension(100, 36));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
            new Color(240, 220, 225)
        ));

        totalOrdersLabel = new JLabel();
        totalOrdersLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        totalOrdersLabel.setForeground(dark);
        totalOrdersLabel.setBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        );

        JPanel tablePanel = new JPanel(new BorderLayout(0, 5));
        tablePanel.setBackground(cream);
        tablePanel.add(totalOrdersLabel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setBackground(cream);
        center.add(formWrapper, BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        add.addActionListener(e -> addOrder());
        delete.addActionListener(e -> deleteOrder());
        clear.addActionListener(e -> clearFields());

        refreshData();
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

    private void styleCombo(JComboBox<String> combo) {

        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setPreferredSize(new Dimension(230, 32));
        combo.setBackground(white);
        combo.setForeground(dark);
    }

    private void styleRadio(JRadioButton radio) {

        radio.setFont(new Font("SansSerif", Font.PLAIN, 12));
        radio.setBackground(white);
        radio.setForeground(dark);
        radio.setFocusPainted(false);
    }

    private void addField(JPanel panel, GridBagConstraints gbc,
                          int row, String text, JComponent field) {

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

    public void refreshData() {

        buyerBox.removeAllItems();
        flowerBox.removeAllItems();

        for (Buyer b : DataManager.buyers) {
            buyerBox.addItem(
                b.getBuyerId() + " - " + b.getBuyerName()
            );
        }

        for (Flower f : DataManager.flowers) {
            flowerBox.addItem(
                f.getFlowerId() + " - " + f.getFlowerName()
            );
        }

        model.setRowCount(0);

        for (Orders o : DataManager.orders) {

            String buyerName = o.getBuyerId();
            String flowerName = o.getFlowerId();

            for (Buyer b : DataManager.buyers) {
                if (b.getBuyerId().equals(o.getBuyerId())) {
                    buyerName = b.getBuyerName();
                    break;
                }
            }

            for (Flower f : DataManager.flowers) {
                if (f.getFlowerId().equals(o.getFlowerId())) {
                    flowerName = f.getFlowerName();
                    break;
                }
            }

            model.addRow(new Object[]{
                o.getOrderId(),
                buyerName,
                flowerName,
                o.getQuantity(),
                o.getOrderDate(),
                o.getStatus()
            });
        }

        totalOrdersLabel.setText(
            "Total Orders: " + DataManager.orders.size()
        );
    }

    private void addOrder() {

        String orderId = orderIdField.getText().trim();

        if (orderId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Order ID.");
            return;
        }

        if (buyerBox.getSelectedItem() == null ||
            flowerBox.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(this,
                "Add a buyer and flower first.");
            return;
        }

        for (Orders o : DataManager.orders) {
            if (o.getOrderId().equals(orderId)) {
                JOptionPane.showMessageDialog(this,
                    "Order ID already exists.");
                return;
            }
        }

        try {

            int quantity = Integer.parseInt(
                quantityField.getText().trim()
            );

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Quantity must be greater than zero.");
                return;
            }

            String buyerId = buyerBox.getSelectedItem()
                .toString().split(" - ")[0];

            String flowerId = flowerBox.getSelectedItem()
                .toString().split(" - ")[0];

            OrderStatus status = getSelectedStatus();

            java.util.Date orderDate =
                (java.util.Date) datePicker.getValue();

            Orders order = new Orders(
                orderId,
                buyerId,
                flowerId,
                quantity,
                Date.fromJavaDate(orderDate),
                status
            );

            DataManager.orders.add(order);
            DataManager.saveOrders();

            refreshData();
            clearFields();

            JOptionPane.showMessageDialog(this,
                "Order added successfully.");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid quantity.");
        }
    }

    private OrderStatus getSelectedStatus() {

        if (confirmed.isSelected()) {
            return OrderStatus.CONFIRMED;
        }

        if (delivered.isSelected()) {
            return OrderStatus.DELIVERED;
        }

        if (cancelled.isSelected()) {
            return OrderStatus.CANCELLED;
        }

        return OrderStatus.PENDING;
    }

    private void deleteOrder() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an order.");
            return;
        }

        String id = model.getValueAt(row, 0).toString();

        DataManager.orders.removeIf(
            o -> o.getOrderId().equals(id)
        );

        DataManager.saveOrders();

        refreshData();
        clearFields();
    }

    private void clearFields() {

        orderIdField.setText("");
        quantityField.setText("");

        pending.setSelected(true);

        datePicker.setValue(new java.util.Date());

        table.clearSelection();
    }
}
