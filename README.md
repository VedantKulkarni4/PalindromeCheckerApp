PalindromeCheckerApp
Use Case Implemented

UC4 – Character Array Based Palindrome Check

Objective

The objective of UC4 is to check whether a string is a palindrome using a character array and the two-pointer technique.

This use case focuses on:

Understanding how to convert a string to a character array (char[])

Implementing efficient comparison using start and end pointers

Reducing unnecessary operations compared to string reversal

Practicing array indexing and loop control

Flow of the Project (UC4)

Program execution begins.

JVM invokes the main() method.

A string is initialized (e.g., "level").

The string is converted into a character array using toCharArray().

Two pointers are initialized: one at the start, one at the end of the array.

Characters at both pointers are compared in a loop.

If all corresponding characters match, the string is a palindrome.

Result is printed on the console.

Program exits successfully.

Running Procedure
Step 1: Compile the Program
javac UseCase4PalindromeCheckerApp.java

Step 2: Run the Program
java UseCase4PalindromeCheckerApp


Ensure Java is installed and properly configured on your system.

Source Code (UC4)
public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {

        // Define the string to check
        String input = "level";

        // Convert string to character array
        char[] charArray = input.toCharArray();

        // Two-pointer approach
        int start = 0;
        int end = charArray.length - 1;

        boolean isPalindrome = true;

        while (start < end) {
            if (charArray[start] != charArray[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("The string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}

Topics Covered in UC4

Class and Main Method

Static Keyword

String to Character Array conversion (toCharArray())

Array Indexing

Two-Pointer Technique

While Loop

Conditional Statements (if-else)

Boolean flag usage

Console Output (System.out.println())

Data Structure Used

char[] – Stores individual characters for index-based manipulation.

Key Concepts Explained
Character Array

Converts a string into a primitive array of characters, allowing direct index access.

Two-Pointer Technique

Uses two pointers (start and end) to compare characters from both ends efficiently.

Time Complexity Awareness

Only half of the array is checked (O(n/2)), reducing computation and avoiding extra memory.

Sample Output
The string "level" is a Palindrome.
Program executed successfully.
