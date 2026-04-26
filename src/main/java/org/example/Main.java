package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their age
        System.out.print("Please enter your age: ");
        double age = scanner.nextDouble();

        // Calculate the number of years remaining until age 100
        double difference = 100-age;
        System.out.println("You have " + difference + " years until you turn 100 years old.");
    }
}