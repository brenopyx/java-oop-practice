package inheritance.animal_kingdom;

public class Dog extends Animal {
    public Dog(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void makeSound() {
        System.out.println("The " + getName() + " does AU AU" );
    }

    public void fetch() {
        System.out.println(getName() + " is fetching");
    }
}
