package example5;

public class Dog extends Animal {
    public Dog(String name) {
        super(name); // calling the constructor of the base class
    }

    @Override
    public void makeSound() {
        System.out.println("Woof woof!");
    }
}
