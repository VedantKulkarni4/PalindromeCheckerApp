import java.util.*;

public class uc13 {

    public static boolean iterativeCheck(String input) {
        int start = 0;
        int end = input.length() - 1;

        while (start < end) {
            if (input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean stackCheck(String input) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static boolean recursiveCheck(String input, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (input.charAt(start) != input.charAt(end)) {
            return false;
        }
        return recursiveCheck(input, start + 1, end - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        input = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        long startTime, endTime;

        startTime = System.nanoTime();
        boolean iterativeResult = iterativeCheck(input);
        endTime = System.nanoTime();
        long iterativeTime = endTime - startTime;

        startTime = System.nanoTime();
        boolean stackResult = stackCheck(input);
        endTime = System.nanoTime();
        long stackTime = endTime - startTime;

        startTime = System.nanoTime();
        boolean recursiveResult = recursiveCheck(input, 0, input.length() - 1);
        endTime = System.nanoTime();
        long recursiveTime = endTime - startTime;

        System.out.println("\nResults:");
        System.out.println("Iterative Approach: " + iterativeResult +
                " | Time: " + iterativeTime + " ns");

        System.out.println("Stack Approach: " + stackResult +
                " | Time: " + stackTime + " ns");

        System.out.println("Recursive Approach: " + recursiveResult +
                " | Time: " + recursiveTime + " ns");

        sc.close();
    }
}