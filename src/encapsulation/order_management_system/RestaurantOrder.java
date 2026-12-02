package encapsulation.order_management_system;

import java.util.ArrayList;
import java.util.List;

import static encapsulation.order_management_system.OrderStatus.*;


public class RestaurantOrder {
    private int orderId;
    private String customerName;
    private List<OrderItem> items;
    private OrderStatus status;
    private double totalPrice;

    public RestaurantOrder(int orderId, String customerName) {
        this.setOrderId(orderId);
        this.setCustomerName(customerName);
        this.items = new ArrayList<>();
        this.status = OPEN;
        this.totalPrice = 0.0;
    }

    public int getOrderId() {
        return orderId;
    }

    private void setOrderId(int orderId) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("The ID value is invalid");
        }else {
            this.orderId = orderId;
        }
    }

    public String getCustomerName() {
        return customerName;
    }

    private void setCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("The customer name is invalid");
        }else {
            this.customerName = customerName;
        }
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void addItem(OrderItem item) {
        if (this.status == OPEN) {
            if (item == null) {
                throw new IllegalArgumentException("The item can't be null");
            }

            this.items.add(item);
            this.totalPrice += item.getUnitPrice() * item.getQuantity();
        }else {
            throw new IllegalStateException("The order isn't open");
        }
    }

    public void removeItem(String productName) {
        if (this.status == OPEN) {
            if (productName == null || productName.isBlank()) {
                throw new IllegalArgumentException("The product name is invalid");
            }

            for (int i = 0; i < this.items.size(); i++) {
                OrderItem item = this.items.get(i);

                if (item.getProductName().equalsIgnoreCase(productName)) {
                    this.totalPrice -= item.getUnitPrice() * item.getQuantity();
                    this.items.remove(i);
                    return;
                }
            }

            throw new IllegalArgumentException("The product doesn't exist in this order");
        }else {
            throw new IllegalStateException("The order isn't open");
        }

    }

    public void updateItemQuantity(String productName, int newQuantity) {
        if (this.status == OPEN) {
            if (productName == null || productName.isBlank()) {
                throw new IllegalArgumentException("The product name is invalid");
            }
            if (newQuantity <= 0) {
                throw new IllegalArgumentException("The quantity must greater than zero");
            }

            for (int i = 0; i < this.items.size(); i++) {
                OrderItem item = this.items.get(i);

                if (item.getProductName().equalsIgnoreCase(productName)) {
                    double oldSubTotal = item.getQuantity() * item.getUnitPrice();
                    item.setQuantity(newQuantity);
                    double newSubTotal = item.getQuantity() * item.getUnitPrice();

                    this.totalPrice += newSubTotal - oldSubTotal;
                    return;
                }else {
                    throw new IllegalArgumentException("The product doesn't exist in this order");
                }
            }
        }else {
            throw new IllegalStateException("The order isn't open");
        }
    }

    public double calculateTotal() {
        double total = 0;

        for(OrderItem item : this.items) {
            total += item.getQuantity() * item.getUnitPrice();
        }
        return total;
    }

    public void completeOrder() {
        if (this.status != OPEN) {
            throw new IllegalStateException("The order isn't open");
        }

        if(this.items.isEmpty()) {
            throw new IllegalStateException("The order has no items");
        }

        this.status = COMPLETED;
    }

    public void cancelOrder() {
        if (this.status != OPEN) {
            throw new IllegalStateException("The order isn't open");
        }

        this.status = CANCELLED;
    }

    public void showOrderInformation() {
        System.out.println("========== RESTAURANT ORDER ==========");
        System.out.println("Order ID: " + getOrderId());
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Status: " + getStatus());
        System.out.println();
        System.out.println("---------- ORDER ITEMS ----------");

        for(OrderItem item : this.items) {
            double subtotal = item.getUnitPrice() * item.getQuantity();

            System.out.println("Product: " + item.getProductName());
            System.out.println("Unit Price: " + item.getUnitPrice());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Subtotal: " + subtotal);
            System.out.println();
        }

        System.out.println("---------------------------------");
        System.out.println("Total Price: " + calculateTotal());
        System.out.println("=================================");
    }
}
