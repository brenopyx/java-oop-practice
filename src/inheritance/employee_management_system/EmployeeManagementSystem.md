## Scenario

A company needs a simple system to manage different types of employees.

All employees share some common information, such as their name, employee ID, and base salary. However, each type of employee has a different way of calculating their final salary.

Your task is to develop this system using Java inheritance.

## 1. Parent Class — Employee

Create a class called `Employee` with the following private attributes:

- `name` (`String`)
- `employeeId` (`String`)
- `baseSalary` (`double`)

### Requirements

- Create a constructor to initialize all attributes.
- Validate the information:
    - Name cannot be null or blank.
    - Employee ID cannot be null or blank.
    - Base salary must be greater than zero.
- Create getters for all attributes.
- Create a method called `calculateSalary()` that returns the employee's base salary.
- Create a method called `showInformation()` to display the employee's information, including the calculated salary.

## 2. Child Class — Developer

Create a class called `Developer` that extends `Employee`.

### Additional Attribute

- `bonus` (`double`)

### Requirements

- Create a constructor that receives the parent's attributes and the bonus.
- Use `super()` to initialize the attributes inherited from `Employee`.
- Validate that the bonus cannot be negative.
- Override `calculateSalary()` to return:

`baseSalary + bonus`

## 3. Child Class — Manager

Create a class called `Manager` that extends `Employee`.

### Additional Attribute

- `managementBonus` (`double`)

### Requirements

- Create a constructor that receives the parent's attributes and the management bonus.
- Use `super()` to initialize the inherited attributes.
- Validate that the management bonus cannot be negative.
- Override `calculateSalary()` to return:

`baseSalary + managementBonus`

## 4. Child Class — SalesRepresentative

Create a class called `SalesRepresentative` that extends `Employee`.

### Additional Attributes

- `monthlySales` (`double`)
- `commissionRate` (`double`)

### Requirements

- Create a constructor that receives the parent's attributes and the additional attributes.
- Use `super()` to initialize the inherited attributes.
- Validate that monthly sales cannot be negative.
- Validate that the commission rate must be greater than zero and cannot exceed 1 (100%).
- Override `calculateSalary()` to return:

`baseSalary + (monthlySales * commissionRate)`

## 5. Main Class — Testing

Create a `Main` class to test your implementation.

Your tests should include:

1. Create one Developer, one Manager, and one SalesRepresentative.
2. Display each employee's information.
3. Call `calculateSalary()` for each employee.
4. Test the validation rules using invalid values.
5. Create a `List<Employee>` containing different employee types.
6. Iterate through the list and call `showInformation()` for each employee.


## 6. Business Rules

- All attributes must be private.
- Child classes must use `extends`.
- Child constructors must use `super()`.
- Each child class must override `calculateSalary()`.
- Use `@Override` when overriding methods.
- Do not duplicate the parent's attributes in child classes.
- Use `IllegalArgumentException` for invalid attribute values.

