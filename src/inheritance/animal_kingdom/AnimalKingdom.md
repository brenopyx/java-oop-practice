You have been hired to develop a simple system that represents different types of animals.

All animals share some common characteristics, such as name, age, and species. However, each type of animal has its own specific behaviors.

Your task is to create a class hierarchy using inheritance, allowing specialized classes to reuse attributes and methods from a common parent class.

## 1. Required Classes

### Animal — Parent Class

Create a class called `Animal` with the following attributes:

- `name` — the animal's name.
- `age` — the animal's age.
- `species` — the animal's species.

**Required methods:**

- `makeSound()` — represents the sound made by the animal.
- `showInformation()` — displays the animal's information.

### Dog — Child Class

Create a class called `Dog` that inherits from `Animal`.

**Required methods:**

- Override `makeSound()` to represent a dog's bark.
- Implement `fetch()` to represent the dog's behavior of fetching an object.

### Cat — Child Class

Create a class called `Cat` that inherits from `Animal`.

**Required methods:**

- Override `makeSound()` to represent a cat's meow.
- Implement `scratch()` to represent the cat's behavior of scratching.

### Bird — Child Class

Create a class called `Bird` that inherits from `Animal`.

**Required methods:**

- Override `makeSound()` to represent a bird's sound.
- Implement `fly()` to represent the bird's ability to fly.

## 2. Business Rules

1. All attributes must be private.
2. Child classes must reuse the constructor of the parent class through `super()`.
3. Use `extends` to establish inheritance.
4. Use `@Override` when overriding inherited methods.
5. Each child class must have its own implementation of `makeSound()`.
6. Specific behaviors (`fetch()`, `scratch()`, and `fly()`) must exist only in their respective classes.
7. The animal's name and species cannot be null or blank.
8. The animal's age cannot be negative.

## 3. Main Class — Required Tests

### Test 1 — Create Animals

- Create one `Dog`, one `Cat`, and one `Bird`.
- Provide valid information for each animal.
- Display the information of each animal.

### Test 2 — Animal Sounds

- Call `makeSound()` for each animal.
- Verify that each animal produces its own sound.

### Test 3 — Specific Behaviors

- Call `fetch()` on the dog.
- Call `scratch()` on the cat.
- Call `fly()` on the bird.

### Test 4 — Inheritance

- Verify that all child classes can access the inherited methods from `Animal`.
- Verify that the parent class contains the common attributes and behaviors.

### Test 5 — Polymorphism (Additional Challenge)

- Create a variable of type `Animal`.
- Assign a `Dog` object to it.
- Call `makeSound()` through that variable.
- Repeat the test with `Cat` and `Bird`.

Observe which implementation of `makeSound()` is executed.

## 4. Additional Questions

After completing the exercise, try to answer:

1. What is the purpose of the `extends` keyword?
2. What is the relationship between a parent class and a child class?
3. Why should common attributes be placed in the parent class?
4. What does `super()` do inside a child class constructor?
5. What is the difference between overriding a method and creating a new method?
6. Why can an `Animal` variable reference a `Dog` object?
7. What happens when an overridden method is called through a parent-class reference?

## 5. Expected Project Structure

```text
animal-kingdom/
└── src/
    └── animal/
        ├── Animal.java
        ├── Dog.java
        ├── Cat.java
        ├── Bird.java
        └── Main.java
```

## 6. Learning Goals

By completing this exercise, you should understand:

- How inheritance works in Java.
- How to create parent and child classes.
- How to reuse attributes and methods.
- How to use `extends` and `super()`.
- How to override inherited methods using `@Override`.
- The basic relationship between inheritance and polymorphism.