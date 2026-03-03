# Palindrome Checker App – Use Case 9
## Recursive Palindrome Checker (Java)

---

## Objective

The objective of the PalindromeChecker App (UC9) is to design and implement a console-based Java application that checks whether a given string is a palindrome using recursion.

This use case focuses on understanding how recursion works internally using the Call Stack and how a problem can be broken into smaller subproblems using recursive calls.

---

## Running Procedure

### Step 1: Save the File
Save the program as:

UseCase9PalindromeCheckerApp.java

### Step 2: Compile the Program
Open terminal or command prompt and run:

javac UseCase9PalindromeCheckerApp.java

### Step 3: Run the Program

java UseCase9PalindromeCheckerApp

### Step 4: Provide Input
Enter a string when prompted and view the result.

---

## Topics Covered

- Recursion
- Base Condition
- Recursive Calls
- Call Stack
- String Manipulation
- Character Comparison
- Time and Space Complexity

---

## Flow of Program

1. Accept input string from the user.
2. Remove spaces and convert the string to lowercase.
3. Call the recursive method with start index as 0 and end index as length - 1.
4. Compare characters at start and end positions.
5. If characters match, recursively call the function for the next inner substring.
6. If characters do not match, return false immediately.
7. When start index becomes greater than or equal to end index, return true (base condition).
8. Display whether the string is a Palindrome or Not a Palindrome.

---

## Working of Use Case

The program uses a recursive method that compares characters from the beginning and end of the string.

If the characters at the start and end positions are equal, the function calls itself with updated indices:

- start + 1
- end - 1

This continues until:

- A mismatch is found (returns false), or
- The start index becomes greater than or equal to the end index (base condition), which means all characters matched.

The Call Stack stores each recursive function call until the base condition is reached. After that, the stack unwinds and returns the final result.

---

## Learning Outcome

After completing this use case, you will be able to:

- Understand how recursion works in Java.
- Identify and implement proper base conditions.
- Trace recursive calls using the Call Stack.
- Break complex problems into smaller subproblems.
- Analyze time and space complexity of recursive algorithms.
- Strengthen logical thinking and problem-solving skills.

---