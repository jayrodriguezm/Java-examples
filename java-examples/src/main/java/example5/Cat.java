package example5;

public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

    public void climb() {
        System.out.println("Climbing climbing...");
    }
}
