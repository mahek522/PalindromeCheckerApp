/**
 * ============================================================
 * MAIN CLASS - UseCase4PalindromeCheckerApp
 * ============================================================
 *
 * Use Case 4: Character Array Based Validation
 *
 * Description:
 * This class validates a palindrome by converting
 * the string into a character array and comparing
 * characters using the two-pointer technique.
 *
 * At this stage, the application:
 * - Converts string to char array
 * - Uses start and end pointers
 * - Compares characters efficiently
 * - Displays the result
 *
 * This reduces extra memory usage.
 *
 * @author Developer
 * @version 4.0
 */
import java.util.Scanner;
public class UseCase4PalindromeCheckerApp
{
    /**
     * Application entry point for UC4.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();
        char[] chars = input.toCharArray();
        boolean result = isPalindrome(chars);
        System.out.println("Input text: "+input);
        System.out.println("Is it a Palindrome? : "+ result);
    }
    public static boolean isPalindrome(char[] chars){
        int start = 0;
        int end = chars.length - 1;
        while(start<end){
            if(chars[start]==chars[end]){
                start++;
                end--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
