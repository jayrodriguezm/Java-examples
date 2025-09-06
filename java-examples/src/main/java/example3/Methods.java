package example3;

public class Methods {

    // Example1
    public static void greet() {
        System.out.println("Hello, I am the greet method");
    }

    // Example 2
    public static int add(int a, int b) {
        return a + b;
    }

    // Example 3 - non static
    public void instanceGreet() {
        System.out.println("Hello, I am the greet method");
    }

    public static void main (String[] args) {
        greet(); // Example 1

        // Example 2
        int sum = add(5, 10);
        System.out.println("Sum: " + sum);

        // Example 3
        Methods instance = new Methods();
        instance.instanceGreet();
    }
}
