package example4;

public class ConditionsAndLoops {
    public static void main (String[] args) {
        // Conditional statements
        // if-else statement
        int number = -10;

        if (number > 0) {
            System.out.println("The number is positive");
        }
        else if(number < 0) {
            System.out.println("The number is negative");
        }
        else {
            System.out.println("The number is zero");
        }

        // switch statement
        int day = 6;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }

        // Looping constructs
        // for loop
        System.out.println("For loop: ");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Index: " + i);
        }

        // While loop
        System.out.println("While loop: ");
        int count = 1;
        while (count <= 5) {
            System.out.println("While index: " + count);
            count++;
        }

        // Do while loop
        count = 0;
        do {
            System.out.println("Do while index: " + count);
            count++;
        } while (count <= 5);
    }
}
