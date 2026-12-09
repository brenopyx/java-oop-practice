### Scenario

A vehicle rental company needs a simple system to manage different types of vehicles.

All vehicles share common information, such as brand, model, year, and daily rental price. However, each type of vehicle has its own rental pricing rules.

Your task is to create a system using inheritance and polymorphism to calculate rental prices according to the vehicle type.

---

## 1. Parent Class — Vehicle

Create a class called `Vehicle` with the following private attributes:

- `brand` — vehicle brand.
- `model` — vehicle model.
- `year` — manufacturing year.
- `dailyRate` — daily rental price.

### Constructor

The constructor must initialize all attributes and validate the received values.

### Methods

- Getters for all attributes.
- `calculateRentalPrice(int days)` — returns the rental price based on the daily rate and number of rental days.
- `showInformation()` — displays the vehicle information and its daily rate.

### Business Rules

- Brand and model cannot be null or blank.
- Year must be greater than 0.
- Daily rate must be greater than 0.
- Rental days must be greater than 0.

---

## 2. Child Class — Car

Create a class called `Car` that inherits from `Vehicle`.

### Additional Attribute

- `numberOfDoors` — number of doors.

### Constructor

The constructor must initialize the parent attributes using `super()` and initialize the additional attribute.

### Methods

- Override `calculateRentalPrice(int days)`.
- The rental price is calculated using the daily rate multiplied by the number of days.
- Add a method called `openTrunk()` that displays a message indicating that the car trunk is open.

### Business Rules

- Number of doors must be greater than 0.

---

## 3. Child Class — Motorcycle

Create a class called `Motorcycle` that inherits from `Vehicle`.

### Additional Attribute

- `engineCapacity` — motorcycle engine capacity in cubic centimeters (cc).

### Constructor

The constructor must initialize the parent attributes using `super()` and initialize the additional attribute.

### Methods

- Override `calculateRentalPrice(int days)`.
- Motorcycles receive a 10% discount on the total rental price.
- Add a method called `performWheelie()` that displays a message indicating that the motorcycle is performing a wheelie.

### Business Rules

- Engine capacity must be greater than 0.

---

## 4. Child Class — Truck

Create a class called `Truck` that inherits from `Vehicle`.

### Additional Attribute

- `loadCapacity` — maximum load capacity in tons.

### Constructor

The constructor must initialize the parent attributes using `super()` and initialize the additional attribute.

### Methods

- Override `calculateRentalPrice(int days)`.
- Trucks have an additional 20% charge on the total rental price.
- Add a method called `loadCargo()` that displays a message indicating that the truck is loading cargo.

### Business Rules

- Load capacity must be greater than 0.

---

## 5. Main Class — Testing

Create a `Main` class to test the system.

Your tests must:

1. Create at least one object of each vehicle type.
2. Display the information of each vehicle.
3. Calculate the rental price for different rental periods.
4. Test the specific methods of each child class.
5. Create a `List<Vehicle>` containing different vehicle types.
6. Use a loop to calculate and display the rental price of each vehicle through the parent reference.
7. Test invalid values using `try-catch`.

---

## 6. General Requirements

- Use `private` attributes.
- Use `extends` to establish inheritance.
- Use `super()` to initialize parent attributes.
- Use `@Override` to override `calculateRentalPrice()`.
- Do not duplicate attributes already defined in the parent class.
- Use `IllegalArgumentException` when invalid values are provided.
- Keep the implementation simple and focused on inheritance and polymorphism.

---

## 7. Expected Learning Outcomes

After completing this exercise, you should be able to:

- Create a parent class and multiple child classes.
- Reuse attributes and methods through inheritance.
- Override methods to implement different behaviors.
- Understand how polymorphism works with a `List<Vehicle>`.
- Apply validation in constructors and methods.