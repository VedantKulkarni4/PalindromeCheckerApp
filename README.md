# Palindrome Checker App – Use Case 13
## Performance Comparison of Palindrome Algorithms (Java)

---

## Objective

The objective of the PalindromeChecker App (UC13) is to compare the performance of different palindrome checking algorithms by measuring their execution time.

This use case focuses on analyzing algorithm efficiency using System.nanoTime() and understanding the practical differences between multiple approaches.

---

## Running Procedure

### Step 1: Save the File
Save the program as:

UseCase13PalindromeCheckerApp.java

### Step 2: Compile the Program
Open terminal or command prompt and run:

javac UseCase13PalindromeCheckerApp.java

### Step 3: Run the Program

java UseCase13PalindromeCheckerApp

### Step 4: Provide Input
Enter a string when prompted.  
The program will execute multiple palindrome algorithms and display their execution times.

---

## Topics Covered

- Algorithm Comparison
- Performance Measurement
- System.nanoTime()
- Iterative Approach
- Stack Data Structure
- Recursion
- Time Complexity Analysis

---

## Flow of Program

1. Accept input string from the user.
2. Normalize the string (remove special characters and convert to lowercase).
3. Execute the Iterative (Two-Pointer) approach.
4. Capture start and end time using System.nanoTime().
5. Execute the Stack-based approach and measure time.
6. Execute the Recursive approach and measure time.
7. Display results and execution times in nanoseconds.

---

## Working of Use Case

The program compares three different palindrome algorithms:

1. Iterative Approach  
   Uses two pointers (start and end) to compare characters directly.

2. Stack Approach  
   Pushes characters onto a stack and compares them in reverse order.

3. Recursive Approach  
   Recursively compares characters from the beginning and end of the string using the call stack.

For each algorithm:
- The start time is captured before execution.
- The end time is captured after execution.
- The difference gives the execution time in nanoseconds.

The results are printed to help analyze which approach performs faster.

---

## Learning Outcome

After completing this use case, you will be able to:

- Measure algorithm performance using System.nanoTime().
- Compare multiple approaches to solve the same problem.
- Understand practical differences between iterative, stack-based, and recursive solutions.
- Analyze execution time in nanoseconds.
- Strengthen understanding of time complexity and algorithm efficiency.

---