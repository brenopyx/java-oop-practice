package encapsulation.order_management_system;

public class Main {
    public static void main(String[] args) {
        // TEST 1 — Create an Order
        System.out.println("\n========== TEST 1 — CREATE AN ORDER ==========");

        RestaurantOrder order1 = null;

        try {
            order1 = new RestaurantOrder(1, "John");

            order1.showOrderInformation();

            System.out.println("Status: " + order1.getStatus());
            System.out.println("Total Price: " + order1.getTotalPrice());

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid order information: " + error.getMessage());
        }

        // TEST 2 — Add Items
        System.out.println("\n========== TEST 2 — ADD ITEMS ==========");

        try {
            OrderItem burger = new OrderItem("Burger", 25.00, 2);
            OrderItem pizza = new OrderItem("Pizza", 40.00, 1);
            OrderItem soda = new OrderItem("Soda", 8.00, 2);

            order1.addItem(burger);
            order1.addItem(pizza);
            order1.addItem(soda);

            order1.showOrderInformation();

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid item information: " + error.getMessage());
        } catch (IllegalStateException error) {
            System.out.println("Invalid order operation: " + error.getMessage());
        }

        // TEST 3 — Remove an Item
        System.out.println("\n========== TEST 3 — REMOVE AN ITEM ==========");

        try {
            order1.removeItem("Pizza");

            order1.showOrderInformation();

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid product: " + error.getMessage());
        } catch (IllegalStateException error) {
            System.out.println("Invalid order operation: " + error.getMessage());
        }

        // TEST 4 — Update Item Quantity
        System.out.println("\n========== TEST 4 — UPDATE ITEM QUANTITY ==========");

        try {
            order1.updateItemQuantity("Burger", 3);

            order1.showOrderInformation();

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid quantity or product: " + error.getMessage());
        } catch (IllegalStateException error) {
            System.out.println("Invalid order operation: " + error.getMessage());
        }

        // TEST 5 — Invalid Item Operations
        System.out.println("\n========== TEST 5 — INVALID ITEM OPERATIONS ==========");

        // Add null item
        try {
            order1.addItem(null);
        } catch (IllegalArgumentException error) {
            System.out.println("Null item rejected: " + error.getMessage());
        }

        // Add item with invalid price
        try {
            OrderItem invalidPrice = new OrderItem("Juice", -5.00, 1);
            order1.addItem(invalidPrice);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid price rejected: " + error.getMessage());
        }

        // Add item with invalid quantity
        try {
            OrderItem invalidQuantity = new OrderItem("Water", 5.00, 0);
            order1.addItem(invalidQuantity);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid quantity rejected: " + error.getMessage());
        }

        // Remove nonexistent product
        try {
            order1.removeItem("Ice Cream");
        } catch (IllegalArgumentException error) {
            System.out.println("Nonexistent product rejected: " + error.getMessage());
        }

        // Update nonexistent product
        try {
            order1.updateItemQuantity("Chocolate", 2);
        } catch (IllegalArgumentException error) {
            System.out.println("Nonexistent product update rejected: " + error.getMessage());
        }

        // Update quantity to zero
        try {
            order1.updateItemQuantity("Burger", 0);
        } catch (IllegalArgumentException error) {
            System.out.println("Zero quantity rejected: " + error.getMessage());
        }

        // Update quantity to a negative number
        try {
            order1.updateItemQuantity("Burger", -2);
        } catch (IllegalArgumentException error) {
            System.out.println("Negative quantity rejected: " + error.getMessage());
        }

        // TEST 6 — Complete an Order
        System.out.println("\n========== TEST 6 — COMPLETE AN ORDER ==========");

        RestaurantOrder order2 = null;

        try {
            order2 = new RestaurantOrder(2, "Mary");
            order2.addItem(new OrderItem("Sandwich", 15.00, 2));
            order2.completeOrder();

            System.out.println("Order status: " + order2.getStatus());

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid information: " + error.getMessage());
        } catch (IllegalStateException error) {
            System.out.println("Invalid order operation: " + error.getMessage());
        }

        // Try adding another item
        try {
            order2.addItem(new OrderItem("Juice", 7.00, 1));
        } catch (IllegalStateException error) {
            System.out.println("Adding item rejected: " + error.getMessage());
        }

        // Try removing an item
        try {
            order2.removeItem("Sandwich");
        } catch (IllegalStateException error) {
            System.out.println("Removing item rejected: " + error.getMessage());
        }

        // Try updating quantity
        try {
            order2.updateItemQuantity("Sandwich", 3);
        } catch (IllegalStateException error) {
            System.out.println("Updating quantity rejected: " + error.getMessage());
        }

        // TEST 7 — Cancel an Order
        System.out.println("\n========== TEST 7 — CANCEL AN ORDER ==========");

        RestaurantOrder order3 = null;

        try {
            order3 = new RestaurantOrder(3, "Peter");
            order3.addItem(new OrderItem("Pasta", 30.00, 1));
            order3.cancelOrder();

            System.out.println("Order status: " + order3.getStatus());

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid information: " + error.getMessage());
        } catch (IllegalStateException error) {
            System.out.println("Invalid order operation: " + error.getMessage());
        }

        // Try adding another item
        try {
            order3.addItem(new OrderItem("Salad", 12.00, 1));
        } catch (IllegalStateException error) {
            System.out.println("Adding item rejected: " + error.getMessage());
        }

        // Try completing the order
        try {
            order3.completeOrder();
        } catch (IllegalStateException error) {
            System.out.println("Completing order rejected: " + error.getMessage());
        }

        // TEST 8 — Invalid Order Construction
        System.out.println("\n========== TEST 8 — INVALID ORDER CONSTRUCTION ==========");

        // Order ID equal to zero
        try {
            new RestaurantOrder(0, "John");
        } catch (IllegalArgumentException error) {
            System.out.println("Zero ID rejected: " + error.getMessage());
        }

        // Negative Order ID
        try {
            new RestaurantOrder(-1, "John");
        } catch (IllegalArgumentException error) {
            System.out.println("Negative ID rejected: " + error.getMessage());
        }

        // Empty customer name
        try {
            new RestaurantOrder(4, "");
        } catch (IllegalArgumentException error) {
            System.out.println("Empty customer name rejected: " + error.getMessage());
        }

        // Null customer name
        try {
            new RestaurantOrder(5, null);
        } catch (IllegalArgumentException error) {
            System.out.println("Null customer name rejected: " + error.getMessage());
        }

    }
        }
