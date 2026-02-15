import java.util.Stack;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 * MAIN CLASS - UseCase13PalindromeCheckerApp
 * ============================================================
 *
 * Use Case 13: Performance Comparison
 *
 * Description:
 * This class measures and compares the execution
 * performance of palindrome validation algorithms.
 *
 * At this stage, the application:
 * - Uses a palindrome strategy implementation
 * - Captures execution start and end time
 * - Calculates total execution duration
 * - Displays benchmarking results
 *
 * This use case focuses purely on performance
 * measurement and algorithm comparison.
 *
 * The goal is to introduce benchmarking concepts.
 *
 * @author Developer
 * @version 13.0
 */
public class UseCase13PalindromeCheckerApp {

    public static void main(String[] args) {

        String input = "level";

        PalindromeStrategy1 stackStrategy = new StackStrategy1();
        PalindromeStrategy1 dequeStrategy = new DequeStrategy1();
        PalindromeStrategy1 arrayStrategy = new ArrayTwoPointerStrategy();

        // Stack strategy timing
        long startTime = System.nanoTime();
        boolean result1 = stackStrategy.checkPalindrome(input);
        long endTime = System.nanoTime();
        long stackTime = endTime - startTime;

        // Deque strategy timing
        startTime = System.nanoTime();
        boolean result2 = dequeStrategy.checkPalindrome(input);
        endTime = System.nanoTime();
        long dequeTime = endTime - startTime;

        // Array (two pointer) strategy timing
        startTime = System.nanoTime();
        boolean result3 = arrayStrategy.checkPalindrome(input);
        endTime = System.nanoTime();
        long arrayTime = endTime - startTime;

        System.out.println("Input : " + input);

        System.out.println("Stack Strategy Result : Is Palindrome? : " + result1);
        System.out.println("Stack Strategy Execution Time   : " + stackTime + " ns");

        System.out.println("Deque Strategy Result : Is Palindrome? : " + result2);
        System.out.println("Deque Strategy Execution Time   : " + dequeTime + " ns");

        System.out.println("Array Strategy Result : Is Palindrome? : " + result3);
        System.out.println("Array Strategy Execution Time   : " + arrayTime + " ns");
    }
}

/**
 * ============================================================
 * INTERFACE - PalindromeStrategy
 * ============================================================
 */
interface PalindromeStrategy1 {
    boolean checkPalindrome(String input);
}

/**
 * Stack based palindrome strategy
 */
class StackStrategy1 implements PalindromeStrategy1 {

    @Override
    public boolean checkPalindrome(String input) {

        if (input == null) {
            return false;
        }

        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        for (char c : input.toCharArray()) {
            if (stack.pop() != c) {
                return false;
            }
        }

        return true;
    }
}

/**
 * Deque based palindrome strategy
 */
class DequeStrategy1 implements PalindromeStrategy1 {

    @Override
    public boolean checkPalindrome(String input) {

        if (input == null) {
            return false;
        }

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : input.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {

            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }

        return true;
    }
}

/**
 * Array + Two Pointer based palindrome strategy
 */
class ArrayTwoPointerStrategy implements PalindromeStrategy1 {

    @Override
    public boolean checkPalindrome(String input) {

        if (input == null) {
            return false;
        }

        char[] arr = input.toCharArray();

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {

            if (arr[start] != arr[end]) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }
}