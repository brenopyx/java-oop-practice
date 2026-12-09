package inheritance.vehicle_rental_system;

public class Vehicle {
    private String brand;
    private String model;
    private int year;
    private double dailyRent;

    public Vehicle(String brand, String model, int year, double dailyRent) {
        this.setBrand(brand);
        this.setModel(model);
        this.setYear(year);
        this.setDailyRent(dailyRent);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("brand can't be invalid");
        }
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("model can't be invalid");
        }
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year <= 0) {
            throw new IllegalArgumentException("year can't be negative or zero");
        }
        this.year = year;
    }

    public double getDailyRent() {
        return dailyRent;
    }

    public void setDailyRent(double dailyRent) {
        if (dailyRent <= 0) {
            throw new IllegalArgumentException("dailyRent can't be negative or zero");
        }
        this.dailyRent = dailyRent;
    }

    public double calculateRentalPrice(int days) {
        return days;
    }

    public void showInformation() {
        System.out.println("---Vehicle Information---");
        System.out.println("Brand: " + getBrand());
        System.out.println("Model: " + getModel());
        System.out.println("Year: " + getYear());
    }
}
