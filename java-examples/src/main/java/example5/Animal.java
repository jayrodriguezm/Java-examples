package example5;

public class Animal {
    // Encapsulation; private field
    private String name;

    // Constructor initializes the 'name' field with the provided value
    public Animal(String name) {
        this.name = name;
    }

    // Getter method:
    public String getName() {
        return name;
    }

    // Method to make a sound
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}
