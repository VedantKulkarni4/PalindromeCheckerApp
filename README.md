PalindromeCheckerApp
Use Case Implemented

UC1 – Application Entry & Welcome Message

Objective

The objective of PalindromeCheckerApp (UC1) is to design and implement the initial structure of a console-based Java application.

This use case focuses on:

Understanding how a Java program starts

Displaying application details

Learning the role of the main() method

Practicing basic console output

This is the foundation step before implementing palindrome checking logic.

Flow of the Project (UC1)

Program execution begins.

JVM loads the uc1 class.

JVM invokes the main() method.

Application name is displayed.

Application version is displayed.

Welcome message is printed.

Program exits.

Running Procedure
Step 1: Compile the Program
javac uc1.java

Step 2: Run the Program
java uc1


Ensure Java is installed and configured in your system PATH.

Source Code (UC1)
public class uc1 {

    // Application Constants
    private static final String APP_NAME = "Palindrome Checker App";
    private static final String VERSION = "Version 1.0.0";

    // Main Method - Entry Point of the Application
    public static void main(String[] args) {

        // Welcome Message
        System.out.println("====================================");
        System.out.println("Welcome to " + APP_NAME);
        System.out.println(VERSION);
        System.out.println("====================================");

        System.out.println("This application checks whether a given string is a palindrome.");
        System.out.println("Program started successfully.");

        // Future palindrome logic will continue from here
    }
}

Topics Covered in UC1

Class in Java

Main Method (public static void main(String[] args))

Static Keyword

String Constants

Console Output (System.out.println())

Basic Application Flow Control

Key Concepts Explained
Class

Acts as a container that holds the application logic.

Main Method

The entry point of any Java application.

Static Keyword

Allows the JVM to invoke the main() method without creating an object.

String Constants

Used to store application name and version.

Console Output

Displays information to the user via the console.

Future Use Cases

UC2 – Hardcoded Palindrome Check

UC3 – User Input Palindrome Check

UC4 – Case-Insensitive Check

UC5 – Ignore Spaces and Special Characters