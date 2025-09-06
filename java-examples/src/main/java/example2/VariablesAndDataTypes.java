package example2;

import java.util.ArrayList;

public class VariablesAndDataTypes {

    public static void main (String[] args) {
        // Declaring and initializing primitive data types
        int age = 25; // integer variable
        double salary = 1000.50; // double variable
        char grade = 'A'; // char variable
        boolean isEmployed = true; // boolean variable

        // Printing primitive data types
        System.out.println("Age: " + age); // Age: 25
        System.out.println("Salary: " + salary); // Salary: 1000.50
        System.out.println("Grade: " + grade); // Grade: A
        System.out.println("Is Employed: " + isEmployed); // Is Employed: true

        // Declaring and initializing a String (reference data type)
        String name = "John Doe";
        System.out.println("Name: " + name); // Name: John Doe

        // Declaring and initializing and array
        int[]  numbers = {1, 2, 3, 4, 5};
        // Printing the array elements
        for (int number: numbers) {
            System.out.println(number);
        }

        // Declaring and initializing an ArrayList (collection)
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        // Printing the ArrayList elements
        System.out.println("ArrayList elements: ");
        for (String fruit: fruits) {
            System.out.println(fruit);
        }
    }
}
