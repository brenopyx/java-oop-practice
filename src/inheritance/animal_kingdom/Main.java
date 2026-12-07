package inheritance.animal_kingdom;

public class Main {
    public static void main(String[] args) {
        // TEST 1 — Create Animals
        System.out.println("\n========== TEST 1 — CREATE ANIMALS ==========");

        Dog dog = null;
        Cat cat = null;
        Bird bird = null;

        try {
            dog = new Dog("Rex", 3, "Dog");
            cat = new Cat("Luna", 2, "Cat");
            bird = new Bird("Kiwi", 1, "Parrot");

            dog.showInformation();
            cat.showInformation();
            bird.showInformation();

        } catch (IllegalArgumentException error) {
            System.out.println("Invalid animal information: " + error.getMessage());
        }


        // TEST 2 — Animal Sounds
        System.out.println("\n========== TEST 2 — ANIMAL SOUNDS ==========");

        try {
            dog.makeSound();
            cat.makeSound();
            bird.makeSound();

        } catch (Exception error) {
            System.out.println("Error executing animal sounds: " + error.getMessage());
        }


        // TEST 3 — Specific Behaviors
        System.out.println("\n========== TEST 3 — SPECIFIC BEHAVIORS ==========");

        try {
            dog.fetch();
            cat.scratch();
            bird.fly();

        } catch (Exception error) {
            System.out.println("Error executing animal behavior: " + error.getMessage());
        }


        // TEST 4 — Inheritance
        System.out.println("\n========== TEST 4 — INHERITANCE ==========");

        try {
            System.out.println("Dog information:");
            dog.showInformation();

            System.out.println("Cat information:");
            cat.showInformation();

            System.out.println("Bird information:");
            bird.showInformation();

        } catch (Exception error) {
            System.out.println("Error displaying inherited information: " + error.getMessage());
        }

        // ADDITIONAL TEST — Invalid Animal Construction
        System.out.println("\n========== ADDITIONAL TEST — INVALID CONSTRUCTION ==========");

        // Empty name
        try {
            new Dog("", 3, "Dog");
        } catch (IllegalArgumentException error) {
            System.out.println("Empty name rejected: " + error.getMessage());
        }

        // Null name
        try {
            new Cat(null, 2, "Cat");
        } catch (IllegalArgumentException error) {
            System.out.println("Null name rejected: " + error.getMessage());
        }

        // Negative age
        try {
            new Bird("Kiwi", -1, "Parrot");
        } catch (IllegalArgumentException error) {
            System.out.println("Negative age rejected: " + error.getMessage());
        }

        // Empty species
        try {
            new Dog("Rex", 3, "");
        } catch (IllegalArgumentException error) {
            System.out.println("Empty species rejected: " + error.getMessage());
        }

        // Null species
        try {
            new Cat("Luna", 2, null);
        } catch (IllegalArgumentException error) {
            System.out.println("Null species rejected: " + error.getMessage());
        }

    }
}
