package example9;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileIO {
    public static void main(String[] args) {
        try {
            // Writing to a file
            FileWriter writer = new FileWriter("src/main/java/example9/example.txt");

            // Write a string to the file
            writer.write("Hello, world!");

            // Close writer
            writer.close();
            System.out.println("Successfully wrote to the file");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file");
            e.printStackTrace();
        }

        // Reading from a file
        try {
            // Create a file object for "example.txt"
            File file = new File("src/main/java/example9/example.txt");

            // Create a scanner object to read the file
            Scanner scanner = new Scanner(file);
            // Read and print each line of the file
            while (scanner.hasNextLine()) {
                String data = scanner.nextLine();
                System.out.println("Read from file: " + data);
            }
            scanner.close();
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file");
            e.printStackTrace();
        }
    }
}
