package javaapplication14;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// Import the Scanner class for user input
import java.util.Scanner;

// Define a class named "GreetingProgram"
public class GreetingProgram {

    // Main method - entry point of the program
    public static void main(String[] args) {

        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask the user for their name
        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // Read the user's name

        // Ask the user for their age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); // Read the user's age

        // Close the scanner to avoid resource leak
        scanner.close();

        // Print a greeting message
        System.out.println("Hello, " + name + "!");
        System.out.println("You are " + age + " years old.");

        // Check if the user is an adult
        if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are a minor.");
        }
    }
}