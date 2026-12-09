package inheritance.vehicle_rental_system;

public class Truck extends Vehicle {
    private int loadCapacity;

    public Truck(String brand, String model, int year,
               double dailyRent,  int loadCapacity) {
        super(brand, model, year, dailyRent);
        this.setLoadCapacity(loadCapacity);
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(int loadCapacity) {
        if  (loadCapacity <= 0) {
            throw new IllegalArgumentException("Load capacity must be greater than zero");
        }
        this.loadCapacity = loadCapacity;
    }

    @Override
    public double calculateRentalPrice(int days) {
        double total;
        total = (getDailyRent() * days);
        return total - (total * 0.2);
    }

    public void loadCargo() {
        System.out.println("Loading Cargo");
    }
}
