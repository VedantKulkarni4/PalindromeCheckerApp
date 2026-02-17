PalindromeCheckerApp
Use Case Implemented

UC2 – Print a Hardcoded Palindrome Result

Objective

The objective of UC2 is to check whether a predefined (hardcoded) string is a palindrome and display the result on the console.

This use case focuses on:

Understanding String manipulation

Implementing loop logic

Using conditional statements

Comparing strings in Java

Flow of the Project (UC2)

Program execution begins.

JVM invokes the main() method.

A hardcoded string ("madam") is initialized.

The string is reversed using a for loop.

The original string is compared with the reversed string.

If both are equal, it is a palindrome.

The result is printed on the console.

Program exits successfully.

Running Procedure
Step 1: Compile the Program
javac uc2.java

Step 2: Run the Program
java uc2


Ensure Java is installed and properly configured in your system.

Source Code (UC2)
public class uc2 {

    public static void main(String[] args) {

        // Hardcoded string (String Literal)
        String word = "madam";

        // Reverse the string
        String reversedWord = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversedWord = reversedWord + word.charAt(i);
        }

        // Check if palindrome using if-else
        if (word.equals(reversedWord)) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}

Topics Covered in UC2

Class in Java

Main Method (public static void main(String[] args))

Static Keyword

String and String Literal

String Methods:

length()

charAt()

equals()

For Loop

Conditional Statement (if-else)

Console Output (System.out.println())

Data Structure Used

String – Used to store and manipulate textual data.

Key Concepts Explained
String Literal

A sequence of characters enclosed in double quotes, stored in the String constant pool.

For Loop

Used to iterate through the string in reverse order.

Conditional Statement

Used to compare the original and reversed string to determine whether it is a palindrome.

Sample Output
The word "madam" is a Palindrome.
Program executed successfully.