package presentation;

import businessLayer.ClientService;
import businessLayer.ProductService;
import businessLayer.OrderService;
import model.Client;
import model.Product;
import model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.lang.reflect.Field;
import java.util.List;

public class MainGUI extends JFrame {

    private final ClientService clientService = new ClientService();
    private final ProductService productService = new ProductService();
    private final OrderService orderService = new OrderService();

    public MainGUI() {
        setTitle("Orders Management");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Clients", createClientPanel());
        tabs.addTab("Products", createProductPanel());
        tabs.addTab("Orders", createOrderPanel());

        add(tabs);
    }

    private JPanel createClientPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTable table = new JTable();
        refreshClientTable(table);

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Email:"));
        form.add(emailField);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        addBtn.addActionListener(e -> {
            clientService.addClient(new Client(0, nameField.getText(), emailField.getText()));
            refreshClientTable(table);
        });

        updateBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            clientService.updateClient(new Client(id, nameField.getText(), emailField.getText()));
            refreshClientTable(table);
        });

        deleteBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            clientService.removeClient(id);
            refreshClientTable(table);
        });

        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(form, BorderLayout.NORTH);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createProductPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTable table = new JTable();
        refreshProductTable(table);

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField stockField = new JTextField();

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(new JLabel("Stock:"));
        form.add(stockField);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        addBtn.addActionListener(e -> {
            productService.addProduct(new Product(0, nameField.getText(),
                    Integer.parseInt(priceField.getText()),
                    Integer.parseInt(stockField.getText())));
            refreshProductTable(table);
        });

        updateBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            productService.updateProduct(new Product(id, nameField.getText(),
                    Integer.parseInt(priceField.getText()),
                    Integer.parseInt(stockField.getText())));
            refreshProductTable(table);
        });

        deleteBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            productService.removeProduct(id);
            refreshProductTable(table);
        });

        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(form, BorderLayout.NORTH);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTable table = new JTable();
        refreshOrderTable(table);

        JComboBox<Client> clientBox = new JComboBox<>();
        JComboBox<Product> productBox = new JComboBox<>();
        JTextField quantityField = new JTextField();

        loadCombos(clientBox, productBox);

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Client:"));
        form.add(clientBox);
        form.add(new JLabel("Product:"));
        form.add(productBox);
        form.add(new JLabel("Quantity:"));
        form.add(quantityField);

        JButton createBtn = new JButton("Create Order");

        createBtn.addActionListener(e -> {
            Client c = (Client) clientBox.getSelectedItem();
            Product p = (Product) productBox.getSelectedItem();
            int qty = Integer.parseInt(quantityField.getText());

            if (c == null || p == null) return;

            if (p.getStock() < qty) {
                JOptionPane.showMessageDialog(this, "Not enough stock!");
                return;
            }

            p.setStock(p.getStock() - qty);
            productService.updateProduct(p);

            Order o = new Order(0, c.getId(), p.getId(), qty);
            orderService.addOrder(o);

            refreshOrderTable(table);
            loadCombos(clientBox, productBox);
        });

        JPanel buttons = new JPanel();
        buttons.add(createBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(form, BorderLayout.NORTH);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshClientTable(JTable table) {
        List<Client> list = clientService.getAllClients();
        table.setModel(buildTableModel(list, Client.class));
    }

    private void refreshProductTable(JTable table) {
        List<Product> list = productService.getAllProducts();
        table.setModel(buildTableModel(list, Product.class));
    }

    private void refreshOrderTable(JTable table) {
        List<Order> list = orderService.getAllOrders();
        table.setModel(buildTableModel(list, Order.class));
    }

    private void loadCombos(JComboBox<Client> clientBox, JComboBox<Product> productBox) {
        clientBox.removeAllItems();
        productBox.removeAllItems();

        for (Client c : clientService.getAllClients()) clientBox.addItem(c);
        for (Product p : productService.getAllProducts()) productBox.addItem(p);
    }

    private <T> DefaultTableModel buildTableModel(List<T> list, Class<T> clazz) {
        Field[] fields = clazz.getDeclaredFields();
        String[] columns = new String[fields.length];

        for (int i = 0; i < fields.length; i++) {
            columns[i] = fields[i].getName();
        }

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (T obj : list) {
            Object[] row = new Object[fields.length];
            for (int i = 0; i < fields.length; i++) {
                fields[i].setAccessible(true);
                try {
                    row[i] = fields[i].get(obj);
                } catch (IllegalAccessException e) {
                    row[i] = null;
                }
            }
            model.addRow(row);
        }
        return model;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}