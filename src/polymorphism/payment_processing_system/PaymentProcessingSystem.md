### Scenario

A company needs a simple payment processing system that supports different payment methods.

The system must support Credit Card, Pix, and Bank Transfer payments.

Each payment method has its own processing fee, but all payment methods must follow the same general structure.

Your task is to implement this system using inheritance and polymorphism.

---

## 1. Parent Class — PaymentMethod

Create a class called `PaymentMethod` with the following private attribute:

- `amount` — the original payment amount.

### Constructor

The constructor must initialize the amount and validate its value.

### Methods

- `getAmount()` — returns the original payment amount.
- `processPayment()` — displays a generic payment processing message.

### Business Rules

- Amount must be greater than 0.
- Invalid values must throw `IllegalArgumentException`.

---

## 2. Child Class — CreditCardPayment

Create a class called `CreditCardPayment` that inherits from `PaymentMethod`.

### Methods

- Override `processPayment()`.
- Credit card payments have a 3% processing fee.
- Display the original amount, processing fee, and final amount.

---

## 3. Child Class — PixPayment

Create a class called `PixPayment` that inherits from `PaymentMethod`.

### Methods

- Override `processPayment()`.
- Pix payments have no processing fee.
- Display the original amount and final amount.

---

## 4. Child Class — BankTransferPayment

Create a class called `BankTransferPayment` that inherits from `PaymentMethod`.

### Methods

- Override `processPayment()`.
- Bank transfers have a fixed processing fee of R$ 2.00.
- Display the original amount, processing fee, and final amount.

---

## 5. Main Class — Testing

Create a `Main` class to test the system.

Your tests must:

1. Create an object of each payment type.
2. Call `processPayment()` for each object.
3. Create a `List<PaymentMethod>` containing different payment types.
4. Use a loop to process all payments through the parent reference.
5. Test invalid payment amounts using `try-catch`.

---

## 6. General Requirements

- Use private attributes.
- Use `extends` to establish inheritance.
- Use `super()` to initialize the parent class.
- Use `@Override` to override `processPayment()`.
- Use `List<PaymentMethod>` to store different payment types.
- Use `IllegalArgumentException` for invalid values.
- Keep the implementation simple and focused on polymorphism.

---

## 7. Expected Learning Outcomes

After completing this exercise, you should understand:

- How polymorphism works.
- How different objects can respond to the same method call.
- How to use a parent class reference to work with different child objects.
- How polymorphism works with collections.