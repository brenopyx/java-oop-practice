### Scenario

A company needs a notification system that supports different ways of communicating with its users.

The system must support Email, SMS, and Push Notifications.

All notifications share a common message, but each notification type has its own recipient information and sending behavior.

Your task is to implement this system using inheritance and polymorphism.

---

## 1. Parent Class — Notification

Create a class called `Notification` with the following private attribute:

- `message` — the content of the notification.

### Constructor

The constructor must initialize the message and validate its value.

### Methods

- `getMessage()` — returns the notification message.
- `send()` — displays a generic notification message.

### Business Rules

- Message cannot be null or blank.
- Invalid values must throw `IllegalArgumentException`.

---

## 2. Child Class — EmailNotification

Create a class called `EmailNotification` that inherits from `Notification`.

### Additional Attributes

- `emailAddress` — recipient's email address.
- `subject` — email subject.

### Methods

- Override `send()`.
- Display the recipient's email address, subject, and message.
- Display a message indicating that the email was sent successfully.

### Business Rules

- Email address cannot be null or blank.
- Email address must contain `@`.
- Subject cannot be null or blank.

---

## 3. Child Class — SMSNotification

Create a class called `SMSNotification` that inherits from `Notification`.

### Additional Attribute

- `phoneNumber` — recipient's phone number.

### Methods

- Override `send()`.
- Display the recipient's phone number and message.
- Display a message indicating that the SMS was sent successfully.

### Business Rules

- Phone number cannot be null or blank.
- Phone number must contain only numeric digits.

---

## 4. Child Class — PushNotification

Create a class called `PushNotification` that inherits from `Notification`.

### Additional Attribute

- `deviceId` — identifier of the recipient's device.

### Methods

- Override `send()`.
- Display the device ID and message.
- Display a message indicating that the push notification was sent successfully.

### Business Rules

- Device ID cannot be null or blank.

---

## 5. Main Class — Testing

Create a `Main` class to test the system.

Your tests must:

1. Create an object of each notification type.
2. Call `send()` for each object.
3. Create a `List<Notification>` containing different notification types.
4. Use a loop to send all notifications through the parent reference.
5. Test invalid values using `try-catch`.

---

## 6. General Requirements

- Use private attributes.
- Use `extends` to establish inheritance.
- Use `super()` to initialize the parent class.
- Use `@Override` to override the `send()` method.
- Use `List<Notification>` to store different notification types.
- Use `IllegalArgumentException` for invalid values.
- Do not duplicate the message attribute in child classes.
- Keep the implementation focused on inheritance and polymorphism.

---

## 7. Expected Learning Outcomes

After completing this exercise, you should understand:

- How different classes can implement the same method differently.
- How polymorphism works with more complex objects.
- How to reuse common attributes through inheritance.
- How to combine validation with inheritance.
- How to work with collections of parent references.