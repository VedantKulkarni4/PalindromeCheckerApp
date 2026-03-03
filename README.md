# Palindrome Checker App – Use Case 12
## Strategy Pattern for Palindrome Algorithms (Advanced)

---

## Objective

The objective of the PalindromeChecker App (UC12) is to design and implement a console-based Java application that dynamically selects different palindrome checking algorithms using the Strategy Design Pattern.

This use case focuses on applying Object-Oriented Programming principles such as interfaces, polymorphism, and dynamic behavior selection at runtime.

---

## Running Procedure

### Step 1: Save the File
Save the program as:

UseCase12PalindromeCheckerApp.java

### Step 2: Compile the Program
Open terminal or command prompt and run:

javac UseCase12PalindromeCheckerApp.java

### Step 3: Run the Program

java UseCase12PalindromeCheckerApp

### Step 4: Choose Strategy and Provide Input
1. Select the palindrome checking strategy:
   - 1 for Stack Strategy
   - 2 for Deque Strategy
2. Enter the string to check.
3. View the result displayed on the console.

---

## Topics Covered

- Interface
- Polymorphism
- Strategy Design Pattern
- Runtime Method Binding
- Encapsulation
- Stack Data Structure
- Deque Data Structure
- String Preprocessing

---

## Flow of Program

1. Define a PalindromeStrategy interface with a check() method.
2. Implement StackStrategy class using Stack data structure.
3. Implement DequeStrategy class using Deque data structure.
4. Create a PalindromeContext class to hold and execute the selected strategy.
5. Accept user choice for selecting the strategy.
6. Inject the chosen strategy into the context at runtime.
7. Execute the selected algorithm to check if the string is a palindrome.
8. Display the result.

---

## Working of Use Case

The program follows the Strategy Design Pattern.

A common interface named PalindromeStrategy defines the method check().  
Multiple classes implement this interface:

- StackStrategy uses a Stack to reverse and compare characters.
- DequeStrategy uses a Deque to compare front and rear characters directly.

The PalindromeContext class allows dynamic injection of the desired strategy at runtime.

Based on user input, the program selects the appropriate strategy and executes the palindrome check without modifying the core logic.

This ensures flexibility, scalability, and clean separation of responsibilities.

---

## Learning Outcome

After completing this use case, you will be able to:

- Understand and implement the Strategy Design Pattern.
- Apply interfaces and polymorphism in Java.
- Dynamically select algorithms at runtime.
- Design flexible and scalable software systems.
- Separate algorithm implementation from execution logic.
- Strengthen advanced Object-Oriented Programming concepts.

---