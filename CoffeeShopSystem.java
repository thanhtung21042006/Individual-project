package CoffeeShopManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;

public class CoffeeShopSystem extends JFrame {

    private java.util.List<MenuItem> menu = new ArrayList<>();
    private java.util.List<Order> orders = new ArrayList<>();

    private DefaultTableModel menuModel = new DefaultTableModel(new Object[]{"Ma", "Ten", "Loai", "Gia"}, 0);
    private JTable menuTable = new JTable(menuModel);

    private DefaultTableModel orderModel = new DefaultTableModel(new Object[]{"MaDon", "KhachHang", "Tong"}, 0);
    private JTable orderTable = new JTable(orderModel);

    public CoffeeShopSystem() {
        setTitle("Quan Ly Quan Ca Phe");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel left = new JPanel(new BorderLayout());
        left.setBorder(BorderFactory.createTitledBorder("Menu"));
        left.add(new JScrollPane(menuTable), BorderLayout.CENTER);
        JPanel leftBtns = new JPanel();
        JButton addMenu = new JButton("Them Mon");
        JButton removeMenu = new JButton("Xoa Mon");
        leftBtns.add(addMenu);
        leftBtns.add(removeMenu);
        left.add(leftBtns, BorderLayout.SOUTH);
        addMenu.addActionListener(e -> addMenuItem());
        removeMenu.addActionListener(e -> removeMenuItem());

        JPanel right = new JPanel(new BorderLayout());
        right.setBorder(BorderFactory.createTitledBorder("Don Hang"));
        right.add(new JScrollPane(orderTable), BorderLayout.CENTER);
        JPanel rightBtns = new JPanel();
        JButton newOrder = new JButton("Tao Don");
        JButton viewOrder = new JButton("Xem Don");
        rightBtns.add(newOrder);
        rightBtns.add(viewOrder);
        right.add(rightBtns, BorderLayout.SOUTH);
        newOrder.addActionListener(e -> createOrder());
        viewOrder.addActionListener(e -> viewOrder());

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setResizeWeight(0.5);
        add(split);
    }

    private void addMenuItem() {
        String id = JOptionPane.showInputDialog(this, "Ma mon:");
        String name = JOptionPane.showInputDialog(this, "Ten mon:");
        String cat = JOptionPane.showInputDialog(this, "Loai:");
        String priceStr = JOptionPane.showInputDialog(this, "Gia:");
        if (id == null || name == null || priceStr == null) {
            return;
        }
        double price = Double.parseDouble(priceStr);
        menu.add(new MenuItem(id, name, cat, price));
        menuModel.addRow(new Object[]{id, name, cat, price});
    }

    private void removeMenuItem() {
        int r = menuTable.getSelectedRow();
        if (r == -1) {
            return;
        }
        String id = menuModel.getValueAt(r, 0).toString();
        menu.removeIf(m -> m.getId().equals(id));
        menuModel.removeRow(r);
    }

    private void createOrder() {
        if (menu.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Menu rong!");
            return;
        }
        String cust = JOptionPane.showInputDialog(this, "Ten khach hang:");
        Order o = new Order("DON" + (orders.size() + 1), cust == null ? "Khach" : cust);
        String mid = JOptionPane.showInputDialog(this, "Nhap ma mon:");
        MenuItem mi = findMenuById(mid);
        if (mi == null) {
            JOptionPane.showMessageDialog(this, "Khong tim thay mon");
            return;
        }
        int qty = Integer.parseInt(JOptionPane.showInputDialog(this, "So luong:"));
        o.addItem(new OrderItem(mi, qty));
        orders.add(o);
        orderModel.addRow(new Object[]{o.getOrderId(), o.getCustomerName(), o.getTotal()});
    }

    private void viewOrder() {
        int r = orderTable.getSelectedRow();
        if (r == -1) {
            return;
        }
        String id = orderModel.getValueAt(r, 0).toString();
        Order o = findOrderById(id);
        if (o == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("Don " + o.getOrderId() + "\nKhach hang: " + o.getCustomerName() + "\n");
        for (OrderItem oi : o.getItems()) {
            sb.append(oi.getItem().getName()).append(" x").append(oi.getQuantity())
                    .append(" = ").append(oi.getSubTotal()).append("\n");
        }
        sb.append("Tong: ").append(o.getTotal());
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private MenuItem findMenuById(String id) {
        for (MenuItem m : menu) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    private Order findOrderById(String id) {
        for (Order o : orders) {
            if (o.getOrderId().equals(id)) {
                return o;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CoffeeShopSystem().setVisible(true));
    }
}
