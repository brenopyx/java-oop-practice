package inheritance.animal_kingdom;

public class Animal {
    private String name;
    private int age;
    private String species;

    public Animal(String name, int age, String species) {
        this.setName(name);
        this.setAge(age);
        this.setSpecies(species);
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The animal name is invalid");
        }else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    private void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("The animal age is invalid");
        }else {
            this.age = age;
        }
    }

    public String getSpecies() {
        return species;
    }

    private void setSpecies(String species) {
        if (species == null || species.isBlank()) {
            throw new IllegalArgumentException("The species name is invalid");
        }else {
            this.species = species;
        }
    }

    public void makeSound() {
        System.out.println("Generic Sound");
    }

    public void showInformation() {
        System.out.println("---" + getName() + " Information---");
        System.out.println("Name: " + this.getName());
        System.out.println("Age: " + this.getAge());
        System.out.println("Species: " + this.getSpecies());
        System.out.println("==========================");
    }
}
