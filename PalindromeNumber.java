package LeetCode;

public class PalindromeNumber {
    
    public static boolean isPalindrome(int x) {

        // if (x < 0) {
        //     return false;
        // }

        String numbers = Integer.toString(x);

        String reverse_numbers = new StringBuilder(numbers).reverse().toString();

        System.out.println(numbers + " " + reverse_numbers);

        return numbers.equals(reverse_numbers);    
    }


    public static void main(String[] args) {
        
        System.out.println(isPalindrome(-101));
    }
}
