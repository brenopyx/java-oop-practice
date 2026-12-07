package inheritance.animal_kingdom;

public class Cat extends Animal {
    public Cat(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void makeSound() {
        System.out.println("The " + getName() + " do MIAU" );
    }

    public void scratch() {
        System.out.println(getName() + " is scratching");
    }
}
