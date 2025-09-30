package CoffeeShopManagementSystem;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {

    private String orderId;
    private String customerName;
    private List<OrderItem> items;
    private Date createdAt;

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.createdAt = new Date();
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem oi) {
        for (OrderItem existing : items) {
            if (existing.getItem().getId().equals(oi.getItem().getId())) {
                existing.setQuantity(existing.getQuantity() + oi.getQuantity());
                return;
            }
        }
        items.add(oi);
    }

    public double getTotal() {
        double sum = 0.0;
        for (OrderItem oi : items) {
            sum += oi.getSubTotal();
        }
        return sum;
    }

    public Date getCreatedAt() {
        return createdAt;
    }
}
