# Palindrome Checker App – Use Case 8
## Linked List Based Palindrome Checker (Java)

---

## Objective

The objective of the PalindromeChecker App (UC8) is to design and implement a console-based Java application that checks whether a given string is a palindrome using a Singly Linked List.

This use case focuses on strengthening core programming fundamentals and understanding linked list operations such as traversal, middle detection, and in-place reversal.

---

## Running Procedure

### Step 1: Save the File
Save the program as:

UseCase8PalindromeCheckerApp.java

### Step 2: Compile the Program
Open terminal or command prompt and run:

javac UseCase8PalindromeCheckerApp.java

### Step 3: Run the Program

java UseCase8PalindromeCheckerApp

### Step 4: Provide Input
Enter a string when prompted and view the result.

---

## Topics Covered

- Singly Linked List
- Node Creation and Linking
- Node Traversal
- Fast and Slow Pointer Technique
- In-Place Reversal of Linked List
- String Manipulation
- Logical Comparison
- Time and Space Complexity

---

## Flow of Program

1. Accept input string from the user.
2. Remove spaces and convert the string to lowercase.
3. Convert the string into a Singly Linked List.
4. Use fast and slow pointers to find the middle of the list.
5. Reverse the second half of the linked list.
6. Compare the first half and the reversed second half.
7. If all characters match, declare it as a Palindrome.
8. Otherwise, declare it as Not a Palindrome.

---

## Working of Use Case

The program first converts the given string into a Singly Linked List where each character becomes a node.

Using the fast and slow pointer technique:
- The slow pointer moves one step at a time.
- The fast pointer moves two steps at a time.
- When the fast pointer reaches the end, the slow pointer will be at the middle.

The second half of the list is reversed in-place without using extra memory.

Then both halves are compared node by node:
- If all corresponding nodes match, the string is a palindrome.
- If any mismatch is found, the string is not a palindrome.

This approach ensures efficient data handling and optimal memory usage.

---

## Learning Outcome

After completing this use case, you will be able to:

- Understand the structure and working of a Singly Linked List.
- Apply the Fast and Slow Pointer Technique effectively.
- Perform in-place reversal of a linked list.
- Compare linked list halves efficiently.
- Analyze time and space complexity of linked list algorithms.
- Strengthen problem-solving skills using data structures in Java.

---