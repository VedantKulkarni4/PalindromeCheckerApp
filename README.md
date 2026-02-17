PalindromeCheckerApp
Use Case Implemented

UC3 – Palindrome Check Using String Reverse

Objective

The objective of UC3 is to check whether a given string is a palindrome by reversing it using a loop and comparing it with the original string.

This use case strengthens understanding of:

Loop iteration

String manipulation

String immutability

String comparison using equals()

Basic palindrome logic

Flow of the Project (UC3)

Program execution begins.

JVM invokes the main() method.

A string is initialized (e.g., "racecar").

An empty string variable is created to store the reversed string.

A for loop iterates from the last character to the first character.

Each character is appended to the reversed string.

The original string is compared with the reversed string using equals().

If both strings are equal, it is a palindrome.

The result is displayed on the console.

Program exits successfully.

Running Procedure
Step 1: Compile the Program
javac UseCase3PalindromeCheckerApp.java

Step 2: Run the Program
java UseCase3PalindromeCheckerApp


Ensure Java is installed and configured properly on your system.

Source Code (UC3)
public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {

        // Define the string to check
        String originalString = "racecar";

        // Variable to store reversed string
        String reversedString = "";

        // Reverse the string using for loop
        for (int i = originalString.length() - 1; i >= 0; i--) {
            reversedString = reversedString + originalString.charAt(i);
        }

        // Compare original and reversed string using equals()
        if (originalString.equals(reversedString)) {
            System.out.println("The string \"" + originalString + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + originalString + "\" is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}

Topics Covered in UC3

Class and Main Method

Static Keyword

String and String Methods

length()

charAt()

equals()

For Loop

String Concatenation (+)

String Immutability

Conditional Statements (if-else)

Console Output

Data Structure Used

String – Used to store and manipulate textual data.

Key Concepts Explained
For Loop

Used to iterate through the string in reverse order.

String Immutability

Strings in Java are immutable. Each time a string is modified, a new String object is created.

String Concatenation

The + operator is used to build the reversed string character by character.

equals() Method

Used to compare the actual content of two strings instead of memory references.

Sample Output
The string "racecar" is a Palindrome.
Program executed successfully.