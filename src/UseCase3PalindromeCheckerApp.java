/**
 * ============================================================
 * MAIN CLASS - UseCase3PalindromeCheckerApp
 * ============================================================
 *
 * Use Case 3: Reverse String Based Palindrome Check
 *
 * Description:
 * This class checks whether a string is a palindrome
 * by reversing the string and comparing it with
 * the original value.
 *
 * At this stage, the application:
 * - Iterates the string in reverse order
 * - Builds a reversed version
 * - Compares original and reversed strings
 * - Displays the validation result
 *
 * This introduces transformation-based validation.
 *
 * @author Developer
 * @version 3.0
 */
public class UseCase3PalindromeCheckerApp
{
    /**
     * Application entry point for UC3.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args){
       String input = args[0];
       String reverse = "";
       for(int i=input.length()-1; i>=0; i--){
           reverse += input.charAt(i);
       }
       System.out.println("Input text : "+input);
       if(input.equals(reverse)){
           System.out.println("Is it a Palindrome? : "+ true);
       }
       else{
           System.out.println("Is it a Palindrome? : "+ false);
       }
    }

}
