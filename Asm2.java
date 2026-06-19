package Asm2;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Asm2 {
    
    public static void addition() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:"); 
        double a = input.nextDouble();
        System.out.println("Enter the second number:"); 
        double b = input.nextDouble();
        double sum = a + b;
        System.out.println("The sum is = " + sum); 
    }

    public static void subtraction() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:"); 
        float a = input.nextFloat();
        System.out.println("Enter the second number:"); 
        float b = input.nextFloat();
        float sub = a - b;
        System.out.println("The difference is = " + sub); 
    }

    public static void multiplication() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:"); 
        float a = input.nextFloat();
        System.out.println("Enter the second number:"); 
        float b = input.nextFloat();
        float mul = a * b;
        System.out.println("The result is = " + mul); 
    }

    public static void division() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:"); 
        float a = input.nextFloat();
        System.out.println("Enter the second number:"); 
        float b = input.nextFloat();
        
        if (b != 0) {
            float divide = a / b;
            System.out.println("The result is = " + divide); 
        } else {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }

    public static void remainder() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number:"); 
        float a = input.nextFloat();
        System.out.println("Enter the second number:"); 
        float b = input.nextFloat();
        
        if (b != 0) {
            float remainder = a % b;
            System.out.println("The remainder is = " + remainder);
        } else {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }

    public static void percent() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:"); 
        double a = input.nextDouble();
        double percent = a * 100;
        System.out.println("Percent of the number is: " + percent + "%"); 
    }  

    public static void multiple() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the last limit number:");
        int limit = input.nextInt();

        System.out.println("Enter the first number:");
        int b = input.nextInt();

        System.out.println("Enter the second number:");
        int c = input.nextInt();

        System.out.println("Multiples of " + b + ":");
        Set<Integer> multiplesB = new HashSet<>();
        for (int i = 1; i * b <= limit; i++) {
            multiplesB.add(i * b);
            System.out.print(i * b + " ");
        }
        System.out.println();

        System.out.println("Multiples of " + c + ":");
        Set<Integer> multiplesC = new HashSet<>();
        for (int i = 1; i * c <= limit; i++) {
            multiplesC.add(i * c);
            System.out.print(i * c + " ");
        }
        System.out.println();

        // Find and display common multiples
        multiplesB.retainAll(multiplesC);
        System.out.println("Common multiples of " + b + " and " + c + ":");
        if (multiplesB.isEmpty()) {
            System.out.println("No common multiples found.");
        } else {
            for (int num : multiplesB) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    public static void menu() {
        System.out.println("**Calculator**");
        System.out.println("Press 1 for Addition");
        System.out.println("Press 2 for Subtraction");
        System.out.println("Press 3 for Multiplication");
        System.out.println("Press 4 for Division");
        System.out.println("Press 5 for Remainder");
        System.out.println("Press 6 for Multiple of Numbers");
        System.out.println("Press 7 for Percent");
        System.out.println("Press 0 to Exit");
        System.out.println("**********");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        while (true) {
            menu();
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    addition();
                    break;
                case 2:
                    subtraction();
                    break;
                case 3:
                    multiplication();
                    break;
                case 4:
                    division();
                    break;
                case 5:
                    remainder();
                    break;
                case 6:
                    multiple();
                    break;
                case 7:
                    percent();
                    break;
                case 0:
                    System.out.println("Exiting the calculator. Goodbye!");
                    input.close();
                    System.exit(0);
                default:
                    System.out.println("Incorrect choice. Please enter a valid option.");
            }
        }
    }

}