/**
 * ============================================================
 * MAIN CLASS - UseCase8PalindromeCheckerApp
 * ============================================================
 *
 * Use Case 8: Linked List Based Palindrome Checker
 *
 * Description:
 * This class checks whether a string is a palindrome
 * using a LinkedList.
 *
 * Characters are added to the list and then compared
 * by removing elements from both ends:
 *
 * - removeFirst()
 * - removeLast()
 *
 * This demonstrates how LinkedList supports
 * double-ended operations for symmetric validation.
 *
 * @author Developer
 * @version 8.0
 */
import java.util.LinkedList;
import java.util.Scanner;
public class UseCase8PalindromeCheckerApp
{
    /**
     * Application entry point for UC8.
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
        LinkedList<Character> list = new LinkedList<>();
        for(char c : input.toCharArray()){
            list.add(c);
        }
        while(list.size()>1){
            char first = list.removeFirst();
            char last = list.removeLast();
            if(first!=last){
                return false;
            }
        }
        return true;
    }

}
