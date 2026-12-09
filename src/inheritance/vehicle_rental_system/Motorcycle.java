package inheritance.vehicle_rental_system;

public class Motorcycle extends Vehicle {
    private int engineCapacity;

    public Motorcycle(String brand, String model, int year,
               double dailyRent,  int engineCapacity) {
        super(brand, model, year, dailyRent);
        this.setEngineCapacity(engineCapacity);
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }
    public void setEngineCapacity(int engineCapacity) {
        if (engineCapacity < 0) {
            throw new IllegalArgumentException("Engine Capacity must be a greater than zero.");
        }
        this.engineCapacity = engineCapacity;
    }

    @Override
    public double calculateRentalPrice(int days) {
        double total;
        total = (getDailyRent() * days);
        return total - (total * 0.1);
    }

    public void performWheelie() {
        System.out.println("Motorcycle performs wheelie");
    }
}
