package polymorphism.shape_calculator;

public abstract class Shape {
    abstract double calculateArea();

    abstract double calculatePerimeter();

    public void showInformation() {
        System.out.println("Area: " +  calculateArea());
        System.out.println("Perimeter: " +  calculatePerimeter());
    }
}
