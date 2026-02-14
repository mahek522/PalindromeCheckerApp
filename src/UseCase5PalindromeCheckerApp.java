/**
 * ============================================================
 * MAIN CLASS - UseCase5PalindromeCheckerApp
 * ============================================================
 *
 * Use Case 5: Stack Based Palindrome Checker
 *
 * Description:
 * This class validates a palindrome using a Stack
 * data structure which follows the LIFO principle.
 *
 * At this stage, the application:
 * - Pushes characters into a stack
 * - Pops them in reverse order
 * - Compares with original sequence
 * - Displays the result
 *
 * This maps stack behavior to reversal logic.
 *
 * @author Developer
 * @version 5.0
 */
import java.util.Scanner;
import java.util.Stack;
public class UseCase5PalindromeCheckerApp
{
    /**
     * Application entry point for UC5.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        boolean result = isPalindrome(input);
        System.out.println("Input text: "+ input);
        System.out.println("Is it a Palindrome? : "+ result);
    }
    public static boolean isPalindrome(String input){
        Stack<Character> stack = new Stack<>();
        for(char c : input.toCharArray()){
            stack.push(c);
        }
        for(char c : input.toCharArray()){
            if(c != stack.pop()){
                return false;
            }
        }
        return true;
    }
}
