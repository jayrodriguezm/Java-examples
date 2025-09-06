package example5;

public class ClassesAndObjects {
    /**
     * Classes & Objects: Think of a class like a breed of animal
     * defining general traits. An object is a specific animal (dog, cat)
     * from that breed with unique traits
     *
     * Extends implements inheritance
     */
    public static void main(String[] args) {
        Dog dog1 = new Dog("Harry");
        System.out.println(dog1.getName());
        dog1.makeSound();

        Dog dog2 = new Dog("Joe");
        System.out.println(dog2.getName());
        dog2.makeSound();

        Cat cat1 = new Cat("Choco");
        System.out.println(cat1.getName());
        cat1.makeSound();
        cat1.climb();

        Cat cat2 = new Cat("Mia");
        System.out.println(cat2.getName());
        cat2.makeSound();
    }
}
