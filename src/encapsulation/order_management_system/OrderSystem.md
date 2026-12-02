# Exercise 3 — Restaurant Order Management System

**Difficulty:** Hard  
**Topics:** Java · OOP · Encapsulation · Constructors · Validation · Exceptions · Collections · Object State Management

---

## 1. Scenario

A restaurant needs a system to manage customer orders.

Each order can contain multiple items, and each item must have information such as its name, unit price, and quantity.

The system must allow employees to create orders, add and remove items, modify quantities, and calculate the total price.

However, the system must ensure that all operations follow the restaurant's business rules.

For example:

- An order cannot be created without a customer name.
- An item cannot have an invalid name or price.
- An order cannot contain items with a quantity equal to zero or less.
- Employees cannot modify an order after it has been completed.
- A cancelled order cannot be completed.
- The total price must always reflect the current items and quantities.

Your task is to implement a system that manages restaurant orders while protecting the object's data and enforcing these rules.

## 2. Class Requirements

Create a class named `RestaurantOrder`.

It must contain the following attributes:

| Attribute | Type | Initial Value |
|---|---|---|
| `orderId` | `int` | Generated or provided through constructor |
| `customerName` | `String` | Provided through constructor |
| `items` | `List<OrderItem>` | Empty list |
| `status` | `OrderStatus` | `OPEN` |
| `totalPrice` | `double` | `0.0` |

You must also create an `OrderItem` class to represent each product added to an order.

### OrderItem Attributes

| Attribute | Type | Description |
|---|---|---|
| `productName` | `String` | Name of the product |
| `unitPrice` | `double` | Price of one unit |
| `quantity` | `int` | Number of units |

### Encapsulation Rules

1. All attributes must be `private`.
2. Attributes cannot be modified directly from outside their respective classes.
3. Do not create public setters that allow unrestricted modification.
4. All modifications must happen through methods that enforce business rules.
5. The order status must only be changed through specific order operations.
6. The item collection must not be exposed in a way that allows external code to modify it directly.
7. The total price must be calculated based on the current order items.

## 3. Constructors

### A. RestaurantOrder Constructor

Create a constructor that receives:

```java
RestaurantOrder(int orderId, String customerName)
```

**Validation Rules:**

- `orderId` must be greater than zero.
- `customerName` cannot be `null`, empty, or contain only whitespace.
- `items` must start as an empty list.
- `status` must start as `OPEN`.
- `totalPrice` must start as `0.0`.

If any information is invalid, throw an `IllegalArgumentException`.

### B. OrderItem Constructor

Create a constructor that receives:

```java
OrderItem(String productName, double unitPrice, int quantity)
```

**Validation Rules:**

- `productName` cannot be `null`, empty, or contain only whitespace.
- `unitPrice` must be greater than zero.
- `quantity` must be greater than zero.

If any information is invalid, throw an `IllegalArgumentException`.

## 4. Required Methods

### A. `addItem()`

Responsible for adding a new item to an order.

Example signature:

```java
addItem(OrderItem item)
```

**Rules:**

- The order must have `OPEN` status.
- The item cannot be `null`.
- The item must be valid.
- The item must be added to the order's collection.
- The total price must be updated after adding the item.

If the order is not open, throw an `IllegalStateException`.

### B. `removeItem()`

Responsible for removing an item from an order.

Example signature:

```java
removeItem(String productName)
```

**Rules:**

- The order must have `OPEN` status.
- The product must exist in the order.
- If the product does not exist, throw an `IllegalArgumentException`.
- The total price must be recalculated after removing the item.

### C. `updateItemQuantity()`

Responsible for changing the quantity of an existing item.

Example signature:

```java
updateItemQuantity(String productName, int newQuantity)
```

**Rules:**

- The order must have `OPEN` status.
- The product must exist in the order.
- The new quantity must be greater than zero.
- The total price must be recalculated after changing the quantity.

If the quantity is invalid, throw an `IllegalArgumentException`.

### D. `calculateTotal()`

Responsible for calculating the order's total price.

The total price must be calculated using:

```text
Total Price = Sum of (Unit Price × Quantity)
```

**Example:**

| Product | Unit Price | Quantity | Subtotal |
|---|---:|---:|---:|
| Hamburger | 25.00 | 2 | 50.00 |
| French Fries | 12.00 | 1 | 12.00 |
| Soda | 7.00 | 2 | 14.00 |
| **Total** | | | **76.00** |

The method must return the total price.

### E. `completeOrder()`

Responsible for completing an order.

**Rules:**

- Only an order with `OPEN` status can be completed.
- An order must contain at least one item.
- After completion, its status must change to `COMPLETED`.
- No additional items can be added or removed.
- The quantity of existing items cannot be modified.

If the order cannot be completed, throw an `IllegalStateException`.

### F. `cancelOrder()`

Responsible for cancelling an order.

**Rules:**

- Only an order with `OPEN` status can be cancelled.
- A completed order cannot be cancelled.
- A cancelled order cannot be modified or completed.
- After cancellation, its status must change to `CANCELLED`.

If the operation is invalid, throw an `IllegalStateException`.

### G. Getters

Create getter methods for the information that needs to be accessed externally:

- `orderId`
- `customerName`
- `status`
- `totalPrice`

You may also create methods to access the order items, but do not expose the internal mutable collection directly.

### H. `showOrderInformation()`

Display the order information in the console.

**Example output:**

```text
========== RESTAURANT ORDER ==========

Order ID: 1001
Customer: John Smith
Status: OPEN

---------- ORDER ITEMS ----------
Product: Hamburger
Unit Price: 25.00
Quantity: 2
Subtotal: 50.00

Product: French Fries
Unit Price: 12.00
Quantity: 1
Subtotal: 12.00

---------------------------------
Total Price: 62.00
=================================
```

The displayed information must reflect the current order state.

## 5. Order Status

Create an enum named `OrderStatus` with the following values:

```java
public enum OrderStatus {
    OPEN,
    COMPLETED,
    CANCELLED
}
```

The order must follow these state transition rules:

| Current Status | Operation | Expected Result |
|---|---|---|
| OPEN | Add item | Allowed |
| OPEN | Remove item | Allowed |
| OPEN | Update quantity | Allowed |
| OPEN | Complete order | Allowed if it contains items |
| OPEN | Cancel order | Allowed |
| COMPLETED | Add item | Rejected |
| COMPLETED | Remove item | Rejected |
| COMPLETED | Update quantity | Rejected |
| COMPLETED | Cancel order | Rejected |
| CANCELLED | Add item | Rejected |
| CANCELLED | Remove item | Rejected |
| CANCELLED | Update quantity | Rejected |
| CANCELLED | Complete order | Rejected |

## 6. Main Class — Testing

Create a `Main` class to test your implementation.

Your tests must include:

### Test 1 — Create an Order

- Create a new order with valid information.
- Display its initial information.
- Verify that its status is `OPEN`.
- Verify that its total price is `0.0`.

### Test 2 — Add Items

- Add at least three different products.
- Display the order information.
- Verify that the total price is correct.

### Test 3 — Remove an Item

- Remove one of the products.
- Verify that the product was removed.
- Verify that the total price was recalculated.

### Test 4 — Update Item Quantity

- Change the quantity of an existing product.
- Verify that the quantity was updated.
- Verify that the total price reflects the new quantity.

### Test 5 — Invalid Item Operations

Try the following operations:

- Add a `null` item.
- Add an item with an invalid price.
- Add an item with an invalid quantity.
- Remove a product that does not exist.
- Update the quantity of a product that does not exist.
- Update a product with a quantity equal to zero.
- Update a product with a negative quantity.

Each invalid operation must be rejected.

### Test 6 — Complete an Order

- Create an order with at least one item.
- Complete the order.
- Verify that its status changed to `COMPLETED`.
- Try adding another item.
- Try removing an item.
- Try changing an item's quantity.

All modification attempts must be rejected.

### Test 7 — Cancel an Order

- Create another order.
- Add at least one item.
- Cancel the order.
- Verify that its status changed to `CANCELLED`.
- Try adding another item.
- Try completing the order.

All invalid operations must be rejected.

### Test 8 — Invalid Order Construction

Try creating orders with:

- An order ID equal to zero.
- A negative order ID.
- An empty customer name.
- A `null` customer name.

Each invalid construction must be rejected.

## 7. Additional Challenges

After implementing the main requirements, try answering these questions:

1. **Encapsulation:** Why shouldn't the `items` collection be publicly accessible?
2. **State Management:** Why is it important to prevent modifications after an order has been completed?
3. **Immutability:** Which attributes could be declared `final`? Explain your choices.
4. **Business Rules:** Why should `completeOrder()` and `cancelOrder()` be responsible for changing the order status?
5. **Data Consistency:** Why must the total price be recalculated whenever an item is added, removed, or modified?
6. **Exceptions:** When should you use `IllegalArgumentException` and when should you use `IllegalStateException` in this system?
7. **Object Independence:** If you create two different orders, should modifying one affect the other? Explain why.

## 8. Suggested Project Structure

```text
restaurant-order-management/
└── src/
    └── restaurant/
        ├── RestaurantOrder.java
        ├── OrderItem.java
        ├── OrderStatus.java
        └── Main.java
```

## 9. Evaluation Criteria

When you finish, your code should demonstrate that you can:

- [ ] Apply encapsulation using `private`.
- [ ] Create constructors with validation.
- [ ] Use `final` appropriately.
- [ ] Work with collections in Java.
- [ ] Control object state through business methods.
- [ ] Implement methods that modify internal collections safely.
- [ ] Calculate values based on object attributes.
- [ ] Use enums to represent object states.
- [ ] Handle exceptions appropriately.
- [ ] Prevent invalid operations after an order is completed or cancelled.
- [ ] Separate responsibilities between classes.
- [ ] Test valid and invalid scenarios.

## 10. Recommended Implementation Order

Do not try to implement everything at once. Follow this sequence:

1. Create the `OrderStatus` enum.
2. Create the `OrderItem` class, its attributes, constructor, and validations.
3. Create the `RestaurantOrder` class and its constructor.
4. Implement the methods for adding and removing items.
5. Implement quantity updates.
6. Implement total price calculation.
7. Implement order completion and cancellation.
8. Implement `showOrderInformation()`.
9. Create the `Main` class and test all scenarios.
10. Complete the additional challenges.

**Goal:** Build a system where each object protects its own data, controls its own state, and prevents operations that violate the restaurant's business rules.