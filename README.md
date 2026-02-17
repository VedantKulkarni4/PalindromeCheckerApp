PalindromeCheckerApp
Use Case Implemented

UC5 – Stack-Based Palindrome Checker

Objective

The objective of UC5 is to check whether a string is a palindrome using a stack data structure.

This use case focuses on:

Understanding stack operations (push and pop)

Implementing palindrome logic using Last In First Out (LIFO) principle

Efficiently reversing characters without manually creating a new string

Practicing use of built-in Java collection classes

Flow of the Project (UC5)

Program execution begins.

JVM invokes the main() method.

A string is initialized (e.g., "madam").

Each character of the string is pushed into a stack.

Characters are popped from the stack to build a reversed string.

Original string is compared with the reversed string using equals().

If both strings are equal, it is a palindrome.

Result is printed on the console.

Program exits successfully.

Running Procedure
Step 1: Compile the Program
javac UseCase5PalindromeCheckerApp.java

Step 2: Run the Program
java UseCase5PalindromeCheckerApp


Ensure Java is installed and configured correctly on your system.

Source Code (UC5)
import java.util.Stack;

public class UseCase5PalindromeCheckerApp {

    public static void main(String[] args) {

        // Define the string to check
        String input = "madam";

        // Create a stack to store characters
        Stack<Character> stack = new Stack<>();

        // Push all characters of the string into the stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // Pop characters from the stack and build reversed string
        String reversed = "";
        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        // Compare original and reversed strings
        if (input.equals(reversed)) {
            System.out.println("The string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}

Topics Covered in UC5

Class and Main Method

Static Keyword

Stack Data Structure (Stack<Character>)

Push and Pop Operations

Looping through characters

String Concatenation (+)

Conditional Statements (if-else)

Console Output (System.out.println())

Data Structure Used

Stack<Character> – Stores individual characters in LIFO order for reversal.

Key Concepts Explained
Stack

A linear data structure that follows Last In First Out (LIFO) principle. Ideal for reversing sequences.

Push Operation

Inserts elements (characters) into the stack.

Pop Operation

Removes elements from the stack in reverse order.

Reversal Logic

The stack naturally reverses the order of characters, making palindrome checking efficient.

Sample Output
The string "madam" is a Palindrome.
Program executed successfully.``