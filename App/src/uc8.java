import java.util.*;

public class UseCase8PalindromeCheckerApp {


    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }


    public static Node reverse(Node head) {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();


        input = input.replaceAll("\\s+", "").toLowerCase();

        if (input.length() == 0) {
            System.out.println("Empty string is a Palindrome.");
            return;
        }


        Node head = new Node(input.charAt(0));
        Node temp = head;

        for (int i = 1; i < input.length(); i++) {
            temp.next = new Node(input.charAt(i));
            temp = temp.next;
        }


        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }


        Node secondHalf = reverse(slow);


        Node firstHalf = head;
        Node checkHalf = secondHalf;

        boolean isPalindrome = true;

        while (checkHalf != null) {
            if (firstHalf.data != checkHalf.data) {
                isPalindrome = false;
                break;
            }
            firstHalf = firstHalf.next;
            checkHalf = checkHalf.next;
        }

        // Output result
        if (isPalindrome) {
            System.out.println("The given string is a Palindrome.");
        } else {
            System.out.println("The given string is NOT a Palindrome.");
        }

        sc.close();
    }
}