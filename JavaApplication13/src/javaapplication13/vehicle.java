/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication13;

/**
 *
 * @author Vrinda
 */
public class vehicle {
    class Vehicle {  // Encapsulation
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {  // Inheritance
    @Override
    void start() {  // Polymorphism (Method Overriding)
        System.out.println("Car is starting...");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();  // Output: Car is starting...
    }
}


 
