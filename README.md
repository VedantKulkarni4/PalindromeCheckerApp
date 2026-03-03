PalindromeChecker App – Use Case 7
Deque-Based Optimized Palindrome Checker (Java)
Project Objective

The PalindromeChecker App (UC7) is a console-based Java application that validates whether a given string is a palindrome using a Deque (Double Ended Queue).

This use case demonstrates how a Deque can efficiently compare characters from both the front and rear ends without requiring separate data structures like Stack and Queue.

The application strengthens understanding of:

Core Java programming

Deque data structure

Front and rear element access

Optimized palindrome validation logic

Use Case 7: Deque-Based Optimized Palindrome Checker
Goal

Use a Deque to compare the first and last characters of a string directly.

Application Flow

User enters a string.

The string is cleaned (remove spaces and convert to lowercase).

Each character is inserted into the Deque.

Remove one character from the front and one from the rear.

Compare both characters.

Repeat until:

The Deque becomes empty, or

Only one character remains.

If all comparisons match → Palindrome
Otherwise → Not a Palindrome

Key Concepts Used

Deque (Double Ended Queue)

Insertion at rear using addLast()

Removal from front using removeFirst()

Removal from rear using removeLast()

Direct front–rear comparison

Optimized data handling

Java Collections Framework

Data Structure Used

Deque (Implemented using ArrayDeque in Java)

Technologies Used

Java

Java Collections Framework

Scanner Class

ArrayDeque Implementation

File Name
UseCase7PalindromeCheckerApp.java
How to Compile and Run
Step 1: Compile the Program
javac UseCase7PalindromeCheckerApp.java
Step 2: Run the Program
java UseCase7PalindromeCheckerApp
Sample Input and Output
Example 1
Enter a string: radar
The given string is a Palindrome.
Example 2
Enter a string: programming
The given string is NOT a Palindrome.
How It Works Internally

If the input is:

RADAR

Deque contains:

R A D A R

Step 1:

Remove First → R

Remove Last → R
Match found.

Step 2:

Remove First → A

Remove Last → A
Match found.

Only one element left → Palindrome confirmed.

If any mismatch occurs during comparison, the string is declared not a palindrome.

Time and Space Complexity

Time Complexity: O(n)

Space Complexity: O(n)

Learning Outcomes

After completing this use case, you will understand:

How a Deque allows insertion and deletion from both ends

The advantage of using a single optimized data structure

How front–rear comparison simplifies palindrome checking

Practical implementation of Deque in Java

Strengthening problem-solving skills using data structures