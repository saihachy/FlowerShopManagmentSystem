
import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    private JTabbedPane tabs;

    private BuyerForm buyerForm;
    private FlowerForm flowerForm;
    private OrdersForm ordersForm;

    private final Color pink = new Color(230, 170, 185);
    private final Color cream = new Color(255, 249, 245);
    private final Color dark = new Color(85, 65, 70);

    public MainMenu() {

        setTitle("Flower Shop Management System");
        setSize(1050, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(cream);

        DataManager.loadData();

        buyerForm = new BuyerForm();
        flowerForm = new FlowerForm();
        ordersForm = new OrdersForm();

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(pink);
        header.setBorder(
            BorderFactory.createEmptyBorder(18, 25, 18, 25)
        );

        JLabel title = new JLabel("FLOWER SHOP MANAGEMENT SYSTEM");
        title.setFont(new Font("Serif", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Manage your flowers, buyers and orders"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(Color.WHITE);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));
        tabs.setBackground(cream);
        tabs.setForeground(dark);

        tabs.addTab("Buyer Management", buyerForm);
        tabs.addTab("Flower Management", flowerForm);
        tabs.addTab("Order Management", ordersForm);

        add(tabs, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Handmade with care | Flower Shop System"
        );
        footer.setFont(new Font("SansSerif", Font.ITALIC, 12));
        footer.setForeground(dark);
        footer.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 10)
        );
        footer.setBackground(cream);
        footer.setOpaque(true);

        add(footer, BorderLayout.SOUTH);

        createMenu();

        tabs.addChangeListener(e -> ordersForm.refreshData());

        getRootPane().setBorder(
            BorderFactory.createLineBorder(pink, 2)
        );
    }

    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(cream);

        JMenu menu = new JMenu("Navigate");
        menu.setFont(new Font("SansSerif", Font.BOLD, 13));

        JMenuItem buyerItem = new JMenuItem("Buyer Management");
        JMenuItem flowerItem = new JMenuItem("Flower Management");
        JMenuItem orderItem = new JMenuItem("Order Management");

        buyerItem.addActionListener(e ->
            tabs.setSelectedComponent(buyerForm)
        );

        flowerItem.addActionListener(e ->
            tabs.setSelectedComponent(flowerForm)
        );

        orderItem.addActionListener(e -> {
            ordersForm.refreshData();
            tabs.setSelectedComponent(ordersForm);
        });

        menu.add(buyerItem);
        menu.add(flowerItem);
        menu.add(orderItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

            new MainMenu().setVisible(true);
        });
    }
}
