## 1. Scenario

A library needs a simple system to manage its books.

Each book must store information such as its title, author, publication year, ISBN, and availability status.

However, the system must prevent invalid information from being stored and ensure that books follow the library's rules.

For example:

- A book cannot have an empty title or author.
- A book cannot be published in a future year.
- An unavailable book cannot be borrowed again.
- A book that has not been borrowed cannot be returned.

Your task is to implement a class called `Book` that follows these rules.

## 2. Class Requirements

Create a class named `Book` with the following attributes:

| Attribute | Type | Initial Value |
|---|---|---|
| `title` | `String` | Provided through constructor |
| `author` | `String` | Provided through constructor |
| `publicationYear` | `int` | Provided through constructor |
| `isbn` | `String` | Provided through constructor |
| `available` | `boolean` | `true` |

### Encapsulation Rules

1. All attributes must be `private`.
2. Attributes cannot be modified directly from outside the class.
3. Do not create setters for every attribute just to allow external modification.
4. Changes to the book's state must happen through methods that enforce business rules.
5. The ISBN must not be changed after the book is created.
6. The availability status must only be changed through borrowing and returning operations.

## 3. Constructor

Create a constructor that receives:

```java
Book(String title, String author, int publicationYear, String isbn)
```

The constructor must validate all received information before initializing the object.

### Validation Rules

- `title` cannot be `null`, empty, or contain only whitespace.
- `author` cannot be `null`, empty, or contain only whitespace.
- `publicationYear` cannot be greater than the current year.
- `publicationYear` must be greater than zero.
- `isbn` cannot be `null`, empty, or contain only whitespace.
- `available` must start as `true`.

If any information is invalid, throw an `IllegalArgumentException`.

**Important:** If the constructor receives invalid information, the object must not be initialized with that invalid data.

## 4. Required Methods

### A. `borrowBook()`

Responsible for borrowing a book.

**Rules:**
- If the book is available, change its status to unavailable.
- If the book is already borrowed, throw an `IllegalStateException`.
- The method must not allow the same book to be borrowed twice without being returned.

### B. `returnBook()`

Responsible for returning a borrowed book.

**Rules:**
- If the book is unavailable, change its status to available.
- If the book is already available, throw an `IllegalStateException`.
- A book cannot be returned if it was never borrowed or has already been returned.

### C. `isAvailable()`

Returns the current availability status.

Expected return type:

```java
boolean
```

### D. Getters

Create getter methods for:

- `title`
- `author`
- `publicationYear`
- `isbn`
- `available`

### E. `showBookInformation()`

Display all book information in the console.

**Expected output example:**

```text
---------- BOOK INFORMATION ----------
Title: Clean Code
Author: Robert C. Martin
Publication Year: 2008
ISBN: 9780132350884
Available: true
--------------------------------------
```

The information displayed must reflect the book's current state.

## 5. Business Rules Summary

| Rule | Expected Behavior |
|---|---|
| Empty title | Reject |
| Empty author | Reject |
| Invalid publication year | Reject |
| Empty ISBN | Reject |
| ISBN modification | Not allowed |
| Borrow an available book | Allow |
| Borrow an unavailable book | Reject |
| Return a borrowed book | Allow |
| Return an available book | Reject |
| Direct attribute modification | Not allowed |

## 6. Main Class — Testing

Create a `Main` class to test your implementation.

Your tests must include:

### Test 1 — Create a Valid Book
- Create a book with valid information.
- Display its information.
- Check its availability.

### Test 2 — Borrow a Book
- Borrow an available book.
- Check whether its availability changed to `false`.

### Test 3 — Borrow an Unavailable Book
- Try to borrow the same book again.
- Verify that an exception is thrown.

### Test 4 — Return a Book
- Return a borrowed book.
- Check whether its availability changed to `true`.

### Test 5 — Return an Available Book
- Try to return the book again.
- Verify that an exception is thrown.

### Test 6 — Invalid Construction

Try creating books with:

- An empty title.
- An empty author.
- A publication year equal to zero.
- A publication year greater than the current year.
- An empty ISBN.

Each invalid case must be rejected.


## 7. Evaluation Criteria

When you finish, your code should demonstrate that you can:

- [ ] Apply encapsulation using `private`.
- [ ] Use `final` to protect immutable information.
- [ ] Create constructors with validation.
- [ ] Implement getters without exposing inappropriate modifications.
- [ ] Control an object's state through methods.
- [ ] Use appropriate exceptions.
- [ ] Separate responsibilities between `Book` and `Main`.
- [ ] Test valid and invalid scenarios.

---

