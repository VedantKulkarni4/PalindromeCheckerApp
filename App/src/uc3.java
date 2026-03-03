public class uc3 {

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
