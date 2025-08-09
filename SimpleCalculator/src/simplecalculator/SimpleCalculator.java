/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simplecalculator;
import java.util.Scanner;
/**
 *
 *  
 */
public class SimpleCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String end = "";
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Welcome to the Simple Calculator Program.");
        
    while (!end.equalsIgnoreCase("yes")) {
        System.out.println("Do you want to add, subtract, multiply, or divide the numbers? Please "
        + "write your response as: 'add,' 'subtract,' 'multiply,' 'divide'");
        String choice = keyboard.nextLine();

        System.out.println("Please enter a number");
        double num1 = keyboard.nextDouble();
        keyboard.nextLine();

        System.out.println("Enter another number");
        double num2 = keyboard.nextDouble();
        keyboard.nextLine();
            
            if (choice.equalsIgnoreCase("add")) {
                double add = num1 + num2;
                System.out.println("Result: " + add);
            } else if (choice.equalsIgnoreCase("subtract")) {
                double subtract = num1 - num2;
                System.out.println("Result: " + subtract);
            } else if (choice.equalsIgnoreCase("multiply")) {
                double multiply = num1 * num2;
                System.out.println("Result: " + multiply);
            } else if (choice.equalsIgnoreCase("divide")) {
                double divide = num1 / num2;
                System.out.println("Result: " + divide);
            }

        System.out.println("Do you want to end the program? Enter 'yes' or 'no'");
        end = keyboard.nextLine();
        System.out.println();
        System.out.println("---------------------------------------------------------");
        System.out.println();

        }
            
    }
    
}
