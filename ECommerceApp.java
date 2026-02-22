package Ecommerce;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Product {
    String name, description;
    double price;

    Product(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }
}

class Customer {
    String name, email, phone;
    Customer(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}

public class ECommerceApp {
    private JFrame frame;
    private JPanel productPanel;
    private JTextArea billArea;
    private Map<Product, Integer> cart = new HashMap<>();
    private java.util.List<Product> electronics = new ArrayList<>();
    private java.util.List<Product> clothing = new ArrayList<>();
    private java.util.List<Product> grocery = new ArrayList<>();
    private java.util.List<Product> furniture = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ECommerceApp().startApp());
    }

    public void startApp() {
        frame = new JFrame("E-Commerce App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 600);
        frame.setLayout(new BorderLayout());

        // Customer details dialog
        getCustomerDetails();

        // Sample products
        electronics.add(new Product("Mobile", 15000, "Nokia Latest Android Mobile 8GB RAM 12MP Camera"));
        electronics.add(new Product("Laptop", 55000, "HP High-performance laptop with 16GB RAM and 1TB HDD"));
        electronics.add(new Product("TV", 30000, "SAMSUNG  43 inch Smart LED TV"));
        electronics.add(new Product("Fridge", 25000, "LG Double Door Refrigerator"));

        clothing.add(new Product("Shirt", 1200, "Cotton Shirt"));
        clothing.add(new Product("Jeans", 2000, "Denim Jeans"));
        clothing.add(new Product("Jacket", 3500, "Leather Jacket"));

        grocery.add(new Product("Vegetables", 500, "Fresh vegetables"));
        grocery.add(new Product("Fruits", 600, "Fresh fruits"));
        grocery.add(new Product("Milk", 50, "Daily milk packet"));
        grocery.add(new Product("Spices", 300, "Organic spices"));

        furniture.add(new Product("Sofa", 15000, "Comfortable 3-seater sofa"));
        furniture.add(new Product("Table", 7000, "Wooden dining table"));
        furniture.add(new Product("Chair", 2000, "Ergonomic chair"));
        furniture.add(new Product("Bed", 18000, "King size bed"));

        // Top panel with category buttons
        JPanel topPanel = new JPanel(new FlowLayout());
        JButton electronicsBtn = new JButton("Electronics");
        JButton clothingBtn = new JButton("Clothing");
        JButton groceryBtn = new JButton("Grocery");
        JButton furnitureBtn = new JButton("Furniture");

        electronicsBtn.addActionListener(e -> showProducts(electronics));
        clothingBtn.addActionListener(e -> showProducts(clothing));
        groceryBtn.addActionListener(e -> showProducts(grocery));
        furnitureBtn.addActionListener(e -> showProducts(furniture));

        topPanel.add(electronicsBtn);
        topPanel.add(clothingBtn);
        topPanel.add(groceryBtn);
        topPanel.add(furnitureBtn);

        // Product display panel
        productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        JScrollPane productScroll = new JScrollPane(productPanel);

        // Bill area
        billArea = new JTextArea(12, 25);
        billArea.setEditable(false);
        JScrollPane billScroll = new JScrollPane(billArea);

        // Cart Panel
        JPanel cartPanel = new JPanel(new BorderLayout());
        JButton generateBillBtn = new JButton("Generate Bill");
        generateBillBtn.addActionListener(e -> generateBill());
        cartPanel.add(generateBillBtn, BorderLayout.NORTH);
        cartPanel.add(billScroll, BorderLayout.CENTER);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(productScroll, BorderLayout.CENTER);
        frame.add(cartPanel, BorderLayout.EAST);

        frame.setVisible(true);
    }

    private void getCustomerDetails() {
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
                "Name:", nameField,
                "Email:", emailField,
                "Phone:", phoneField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "Enter Customer Details", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            Customer customer = new Customer(nameField.getText(), emailField.getText(), phoneField.getText());
            JOptionPane.showMessageDialog(null, "Welcome " + customer.name + "!");
        } else {
            System.exit(0);
        }
    }

    private void showProducts(java.util.List<Product> products) {
        productPanel.removeAll();
        for (Product p : products) {
            JPanel panel = new JPanel(new BorderLayout());
            JLabel nameLabel = new JLabel(p.name + " - ₹" + p.price);
            JLabel descLabel = new JLabel(p.description);

            JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton addBtn = new JButton("Add");
            JButton removeBtn = new JButton("Remove");

            addBtn.addActionListener(e -> addToCart(p));
            removeBtn.addActionListener(e -> removeFromCart(p));

            rightPanel.add(addBtn);
            rightPanel.add(removeBtn);

            panel.add(nameLabel, BorderLayout.NORTH);
            panel.add(descLabel, BorderLayout.CENTER);
            panel.add(rightPanel, BorderLayout.EAST);

            productPanel.add(panel);
        }
        productPanel.revalidate();
        productPanel.repaint();
    }

    private void addToCart(Product p) {
        cart.put(p, cart.getOrDefault(p, 0) + 1);
        JOptionPane.showMessageDialog(frame, p.name + " added to cart!");
    }

    private void removeFromCart(Product p) {
        if (cart.containsKey(p)) {
            int qty = cart.get(p);
            if (qty > 1) {
                cart.put(p, qty - 1);
            } else {
                cart.remove(p);
            }
            JOptionPane.showMessageDialog(frame, p.name + " removed from cart!");
        } else {
            JOptionPane.showMessageDialog(frame, p.name + " not in cart!");
        }
    }

    private void generateBill() {
        StringBuilder bill = new StringBuilder("------ BILL ------\n**** Thank You for Shopping****\n");
        double total = 0;
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            double cost = p.price * qty;
            bill.append(p.name).append(" x ").append(qty).append(" = ₹").append(cost).append("\n");
            total += cost;
        }
        bill.append("------------------\nTotal: ₹").append(total).append("\n");
        billArea.setText(bill.toString());
    }
}