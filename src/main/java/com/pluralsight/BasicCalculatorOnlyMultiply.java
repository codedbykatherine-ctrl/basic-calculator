package com.pluralsight;

// I must input scanner , it's the tool that lets java read keyboard input
// think of this like plugging in a keyboard for my program

import java.util.Scanner;

public class BasicCalculatorOnlyMultiply {
    public static void main(String [] args) {
        // I have to create a scanner tool
        // I create once at the top and reuse it throughout
        // System.in means "listen to the keyboard"

        Scanner scanner = new Scanner(System.in);

        //Step 1: - INPUT - ask user to enter the first number
        //System.out.print() - this prints without moving to a new line
        //System.out.println() - prints AND moves to a new line
        // use print () here so the user types on the same line

        System.out.print("Enter the first number: ");
        double firstNumber = scanner.nextDouble();

        //nextDouble() waits for the user to type a number and press enter
        // it reads decimal numbers like 5,0. 12.5, 100.0
        // double can also store whole numbers
        // java will store whole number as 5.0 even if user typed only 5

        //Step 2:- Input: ask the user for the second number
        // same pattern as above - ask then read

        System.out.print("Enter second number: ");
        double secondNumber= scanner.nextDouble();

        //Step 3 : Input - show the menu and ask for an operation
        // printlin() is used here because we need a new line after
        // each menu option -  it makes it look clean and readable

        System.out.println("Possible calculations:");
        System.out.println("  (A)dd");
        System.out.println("  (S)ubtract");
        System.out.println("  (M)ultiply");
        System.out.println("  (D)ivide");
        System.out.println("Please select an option: ");



        String userChoice = scanner.next();

        //next() reads a single word/ character the user types
        // If they type "M" and press enter , userChoice = "M"

        // Convert to UPPERCASE so "m" and "M" both work
        // This is called being " defensive" - handle user mistakes!

        userChoice = userChoice.toUpperCase();

        // Step 4: PROCESS AND OUTPUT
        //ONLY  for this exercise , ALWAYS multiply regardless of choice
        // BUT I still show the menu and read the choice, I just
        //do not use it to change the operation just yet

        // The switch statement is set up correctly for future use
        //but every case currently multiplies (as instructed)

        double result = firstNumber * secondNumber;

        // this is how we display the result  in the required format:
        //5.0 * 12.0 = 60.0
        // the int cast removes the .o for the whole numbers - cleaner output

        System.out.println("Answer:" + firstNumber + " * " + secondNumber + "=" + result);

        //CLEANUP: Always close the Scanner when done
        // good practice - frees up system resources

        scanner.close();





    }

}
