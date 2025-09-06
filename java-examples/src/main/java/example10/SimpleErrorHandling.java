package example10;

public class SimpleErrorHandling {
    public static void main(String[] args) {
        try {
            // Example of handling an AritmeticException
            int result = 10 / 0;
            System.out.println("Result : " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed");
            throw new RuntimeException(e);
        }

        try {
            // Example exception: NumberFormatException
            String invalidNumber = "abc";
            int number = Integer.parseInt(invalidNumber);
            System.out.println("Number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format.");
            throw new RuntimeException(e);
        }
    }
}
