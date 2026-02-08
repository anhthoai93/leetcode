package easy;

public class Palindrome {
    public static void main(String[] args) {
        // Test cases
        System.out.println(isPalindrome(121));   // true
        System.out.println(isPalindrome(-121));  // false
        System.out.println(isPalindrome(10));    // false
        System.out.println(isPalindrome(0));     // true
        System.out.println(isPalindrome(1221));  // true
    }

    public static boolean isPalindrome(int x) {
        // x % 10, nghia la ko co so nao so ko dung dau vi du 010, ngoai tru so 0
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int reverseHalf = 0;
        while (x > reverseHalf) {
            reverseHalf = reverseHalf * 10 + x % 10;
            x = x / 10;
        }
        return reverseHalf == x || x == reverseHalf / 10;
    }
    public static boolean isPalindrome1(int x) {
        // Negative numbers are not palindromes
        if (x < 0) {
            return false;
        }
        
        // Single digit numbers are palindromes
        if (x < 10) {
            return true;
        }
        
        // Reverse the number and compare with original
        int original = x;
        int reversed = 0;
        
        while (x > 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        
        return original == reversed;
    }
}
 