
/**
 * ============================================================
 * MAIN CLASS - UseCase7PalindromeCheckerApp
 * ============================================================
 *
 * Use Case 7: Deque Based Optimized Palindrome Checker
 *
 * Description:
 * This class validates a palindrome using a Deque
 * (Double Ended Queue).
 *
 * Characters are inserted into the deque and then
 * compared by removing elements from both ends:
 *
 * - removeFirst()
 * - removeLast()
 *
 * This avoids reversing the string and provides an
 * efficient front-to-back comparison approach.
 *
 * This use case demonstrates optimal bidirectional
 * traversal using Deque.
 *
 * @author Developer
 * @version 7.0
 */
import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.Deque;
public class UseCase7PalindromeCheckerApp
{
    /**
     * Application entry point for UC7.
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
        Deque<Character> deque = new ArrayDeque<>();
        for(char c : input.toCharArray()){
            deque.addLast(c);
        }
        while(deque.size()>1){
           char front =  deque.removeFirst();
           char rear = deque.removeLast();
           if(front!=rear){
               return false;
           }
        }
        return true;
    }
}
