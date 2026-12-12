package polymorphism.shape_calculator;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // 1. Creating shapes
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        Triangle triangle = new Triangle(3, 4, 5);

        // 2. Testing individual objects
        System.out.println("===== Individual Shape Tests =====");

        circle.showInformation();
        System.out.println("-------------------------");

        rectangle.showInformation();
        System.out.println("-------------------------");

        triangle.showInformation();
        System.out.println("-------------------------");

        // 3. Testing polymorphism
        System.out.println("\n===== Polymorphism Test =====");

        List<Shape> shapes = new ArrayList<>();

        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(triangle);

        for (Shape shape : shapes) {
            shape.showInformation();
            System.out.println("-------------------------");
        }

        // 4. Testing invalid Circle values
        System.out.println("\n===== Invalid Circle Tests =====");

        try {
            Circle invalidCircle = new Circle(0);
        } catch (IllegalArgumentException error) {
            System.out.println("Circle Error: " + error.getMessage());
        }

        try {
            Circle invalidCircle = new Circle(-5);
        } catch (IllegalArgumentException error) {
            System.out.println("Circle Error: " + error.getMessage());
        }

        // 5. Testing invalid Rectangle values
        System.out.println("\n===== Invalid Rectangle Tests =====");

        try {
            Rectangle invalidRectangle = new Rectangle(0, 5);
        } catch (IllegalArgumentException error) {
            System.out.println("Rectangle Error: " + error.getMessage());
        }

        try {
            Rectangle invalidRectangle = new Rectangle(5, -2);
        } catch (IllegalArgumentException error) {
            System.out.println("Rectangle Error: " + error.getMessage());
        }

        // 6. Testing invalid Triangle values
        System.out.println("\n===== Invalid Triangle Tests =====");

        try {
            Triangle invalidTriangle = new Triangle(0, 4, 5);
        } catch (IllegalArgumentException error) {
            System.out.println("Triangle Error: " + error.getMessage());
        }

        try {
            Triangle invalidTriangle = new Triangle(-3, 4, 5);
        } catch (IllegalArgumentException error) {
            System.out.println("Triangle Error: " + error.getMessage());
        }

        try {
            Triangle invalidTriangle = new Triangle(1, 2, 5);
        } catch (IllegalArgumentException error) {
            System.out.println("Triangle Error: " + error.getMessage());
        }

        try {
            Triangle invalidTriangle = new Triangle(2, 3, 5);
        } catch (IllegalArgumentException error) {
            System.out.println("Triangle Error: " + error.getMessage());
        }
    }
}

