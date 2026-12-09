package inheritance.vehicle_rental_system;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();

        try {
            Car car1 = new Car("Toyota", "Corolla", 2023, 150, 4);
            Motorcycle motorcycle1 = new Motorcycle("Honda", "CB 500", 2023, 100, 500);
            Truck truck1 = new Truck("Volvo", "FH 540", 2023, 500, 30);

            vehicles.add(car1);
            vehicles.add(motorcycle1);
            vehicles.add(truck1);
        }catch (IllegalArgumentException error) {
            System.out.println("Error message: " + error.getMessage());
        }

        for (Vehicle vehicle : vehicles) {
            vehicle.showInformation();
            System.out.println("Rental Price: " + vehicle.calculateRentalPrice(5));
            System.out.println("=============================");
        }


// ========== INVALID VALUE TESTS ==========

        System.out.println("\n========== INVALID VALUE TESTS ==========");

// 1. Invalid brand
        try {
            Car invalidCar = new Car("", "Corolla", 2023, 150, 4);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid brand: " + error.getMessage());
        }

// 2. Invalid model
        try {
            Car invalidCar = new Car("Toyota", "", 2023, 150, 4);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid model: " + error.getMessage());
        }

// 3. Invalid year
        try {
            Car invalidCar = new Car("Toyota", "Corolla", 0, 150, 4);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid year: " + error.getMessage());
        }

// 4. Invalid daily rate
        try {
            Car invalidCar = new Car("Toyota", "Corolla", 2023, -150, 4);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid daily rate: " + error.getMessage());
        }

// 5. Invalid number of doors
        try {
            Car invalidCar = new Car("Toyota", "Corolla", 2023, 150, 0);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid number of doors: " + error.getMessage());
        }

// 6. Invalid engine capacity
        try {
            Motorcycle invalidMotorcycle =
                    new Motorcycle("Honda", "CB 500", 2023, 100, 0);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid engine capacity: " + error.getMessage());
        }

// 7. Invalid load capacity
        try {
            Truck invalidTruck =
                    new Truck("Volvo", "FH 540", 2023, 500, 0);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid load capacity: " + error.getMessage());
        }

// 8. Zero rental days
        try {
            Car car = new Car("Toyota", "Corolla", 2023, 150, 4);
            car.calculateRentalPrice(0);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid rental days: " + error.getMessage());
        }

// 9. Negative rental days
        try {
            Car car = new Car("Toyota", "Corolla", 2023, 150, 4);
            car.calculateRentalPrice(-5);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid rental days: " + error.getMessage());
        }

    }
}
