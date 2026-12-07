package inheritance.animal_kingdom;

public class Bird extends Animal{
    public Bird(String name, int age, String species) {
        super(name, age, species);
    }

    @Override
    public void makeSound() {
        System.out.println("The " + getName() + " goes PIU PIU" );
    }

    public void fly() {
        System.out.println(getName() + " is flying");
    }
}
