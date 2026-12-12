### Scenario

A geometry application needs a system to calculate the area and perimeter of different geometric shapes.

The system must support circles, rectangles, and triangles.

All shapes share common behaviors, but each shape has its own formulas for calculating area and perimeter.

Your task is to implement this system using inheritance and polymorphism.

---

## 1. Parent Class — Shape

Create a class called `Shape` with the following method:

- `calculateArea()` — returns the area of the shape.
- `calculatePerimeter()` — returns the perimeter of the shape.
- `showInformation()` — displays the shape information, including its area and perimeter.

For this exercise, `Shape` must be an abstract class.

### Requirements

- Declare `calculateArea()` and `calculatePerimeter()` as abstract methods.
- Implement `showInformation()` as a regular method.
- Do not create objects directly from the `Shape` class.

---

## 2. Child Class — Circle

Create a class called `Circle` that inherits from `Shape`.

### Attribute

- `radius` — the radius of the circle.

### Methods

- Implement `calculateArea()`.
- Implement `calculatePerimeter()`.

### Formulas

- Area: π × radius²
- Perimeter: 2 × π × radius

### Business Rules

- Radius must be greater than 0.
- Invalid values must throw `IllegalArgumentException`.

---

## 3. Child Class — Rectangle

Create a class called `Rectangle` that inherits from `Shape`.

### Attributes

- `width` — the width of the rectangle.
- `height` — the height of the rectangle.

### Methods

- Implement `calculateArea()`.
- Implement `calculatePerimeter()`.

### Formulas

- Area: width × height
- Perimeter: 2 × (width + height)

### Business Rules

- Width must be greater than 0.
- Height must be greater than 0.
- Invalid values must throw `IllegalArgumentException`.

---

## 4. Child Class — Triangle

Create a class called `Triangle` that inherits from `Shape`.

### Attributes

- `sideA`
- `sideB`
- `sideC`

### Methods

- Implement `calculateArea()`.
- Implement `calculatePerimeter()`.

### Formulas

- Perimeter: sideA + sideB + sideC
- Area: use Heron's formula.

Heron's formula:

s = (sideA + sideB + sideC) / 2

Area = √(s × (s - sideA) × (s - sideB) × (s - sideC))

### Business Rules

- All sides must be greater than 0.
- The sum of any two sides must be greater than the third side.
- Invalid values must throw `IllegalArgumentException`.

---

## 5. Main Class — Testing

Create a `Main` class to test the system.

Your tests must:

1. Create an object of each shape.
2. Display the information of each shape.
3. Calculate the area and perimeter of each shape.
4. Create a `List<Shape>` containing different shape types.
5. Use a loop to display the information of all shapes through the parent reference.
6. Test invalid values using try-catch.

---

## 6. General Requirements

- Use private attributes.
- Use `extends` to establish inheritance.
- Use `abstract` methods in the parent class.
- Use `@Override` in the child classes.
- Use `List<Shape>` to store different shape types.
- Use `Math.PI` for π.
- Use `Math.sqrt()` for square root calculations.
- Use `IllegalArgumentException` for invalid values.
- Keep the implementation focused on abstraction and polymorphism.

---

## 7. Expected Learning Outcomes

After completing this exercise, you should understand:

- How abstract classes work.
- How abstract methods define a common contract.
- How different subclasses implement the same methods.
- How polymorphism works with abstract classes.
- How to use collections to manage different object types.
- How to apply mathematical formulas in object-oriented programming.