# Palindrome Checker App – Use Case 10
## Case-Insensitive & Space-Ignored Palindrome Checker (Java)

---

## Objective

The objective of the PalindromeChecker App (UC10) is to design and implement a console-based Java application that checks whether a given string is a palindrome while ignoring spaces, special characters, and letter case differences.

This use case focuses on string preprocessing and normalization before applying palindrome logic.

---

## Running Procedure

### Step 1: Save the File
Save the program as:

UseCase10PalindromeCheckerApp.java

### Step 2: Compile the Program
Open terminal or command prompt and run:

javac UseCase10PalindromeCheckerApp.java

### Step 3: Run the Program

java UseCase10PalindromeCheckerApp

### Step 4: Provide Input
Enter a string when prompted and view the result.

---

## Topics Covered

- String Preprocessing
- Regular Expressions
- Case Normalization
- Two-Pointer Technique
- Character Comparison
- Time and Space Complexity

---

## Flow of Program

1. Accept input string from the user.
2. Normalize the string by:
    - Removing spaces and special characters using regular expressions.
    - Converting all characters to lowercase.
3. Initialize two pointers:
    - One at the beginning of the string.
    - One at the end of the string.
4. Compare characters at both positions.
5. If characters match, move both pointers inward.
6. If any mismatch occurs, declare it as Not a Palindrome.
7. If all characters match until pointers cross, declare it as a Palindrome.

---

## Working of Use Case

The program first preprocesses the input string to remove all non-alphanumeric characters and convert it to lowercase.

For example:

Input:  
A man a plan a canal Panama

After normalization:  
amanaplanacanalpanama

Then, the program uses the two-pointer technique to compare characters from both ends of the string.

If all corresponding characters match, the string is identified as a palindrome.  
If any mismatch is found, the program stops and returns false.

This approach ensures accurate palindrome validation regardless of spaces, punctuation, or letter case.

---

## Learning Outcome

After completing this use case, you will be able to:

- Perform string preprocessing using regular expressions.
- Apply case normalization effectively.
- Implement the two-pointer technique.
- Handle real-world input variations in string problems.
- Analyze time and space complexity of string algorithms.
- Strengthen logical thinking and problem-solving skills in Java.

---