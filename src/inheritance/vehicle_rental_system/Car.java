package inheritance.vehicle_rental_system;

public class Car extends Vehicle {
    private int numbersOfDoors;

    public Car(String brand, String model, int year,
               double dailyRent,  int numbersOfDoors) {
        super(brand, model, year, dailyRent);
        this.setNumbersOfDoors(numbersOfDoors);
    }

    public int getNumbersOfDoors() {
        return numbersOfDoors;
    }

    public void setNumbersOfDoors(int numbersOfDoors) {
        if  (numbersOfDoors < 2) {
            throw new IllegalArgumentException("Number of Doors must be greater than or equal to 2");
        }
        this.numbersOfDoors = numbersOfDoors;
    }

    @Override
    public double calculateRentalPrice(int days) {
        return getDailyRent() * days;
    }

    public void openTrunk() {
        System.out.println("Opening Trunk");
    }
}
