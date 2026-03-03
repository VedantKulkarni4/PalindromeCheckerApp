PalindromeChecker App – Use Case 6
Queue + Stack Based Palindrome Validation (Java)
Project Objective

The PalindromeChecker App (UC6) is a console-based Java application that checks whether a given string is a palindrome using Queue (FIFO) and Stack (LIFO) data structures.

This use case demonstrates the behavioral difference between:

Queue → First In First Out (FIFO)

Stack → Last In First Out (LIFO)

The application strengthens understanding of:

Core Java programming

Data Structures (Queue and Stack)

Logical comparison techniques

Use Case 6: Queue + Stack Based Palindrome Check
Goal

Demonstrate the difference between FIFO and LIFO using Queue and Stack.

Application Flow

User enters a string.

The string is cleaned (remove spaces and convert to lowercase).

Each character is:

Enqueued into a Queue

Pushed into a Stack

Characters are removed:

Using Dequeue from Queue

Using Pop from Stack

Compare both outputs.

If all characters match → Palindrome
Otherwise → Not a Palindrome

Key Concepts Used

Queue – Linear data structure following FIFO principle

Stack – Linear data structure following LIFO principle

Enqueue and Dequeue Operations

Push and Pop Operations

Logical Comparison

String Manipulation

Java Collections Framework

Technologies Used

Java

Java Collections Framework

Scanner Class

Queue (LinkedList implementation)

Stack Class

File Name
UseCase6PalindromeCheckerApp.java
How to Compile and Run
Step 1: Compile the Program
javac UseCase6PalindromeCheckerApp.java
Step 2: Run the Program
java UseCase6PalindromeCheckerApp
Sample Input and Output
Example 1
Enter a string: madam
The given string is a Palindrome.
Example 2
Enter a string: hello
The given string is NOT a Palindrome.
How It Works Internally

If the input is:

MADAM

Queue Output (FIFO):

M A D A M

Stack Output (LIFO):

M A D A M

Since both match → Palindrome

If the input is:

HELLO

Queue Output:

H E L L O

Stack Output:

O L L E H

Mismatch found → Not a Palindrome

Learning Outcomes

After completing this use case, you will understand:

Difference between FIFO and LIFO

How Queue and Stack behave differently

How to implement data structures in Java

How logical comparison helps in solving real-world problems

Strengthening core programming fundamentals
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