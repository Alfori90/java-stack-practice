import java.util.Stack;

class PalindromeChecker {
    /**
     * TO-DO: Use a Stack to determine if a string is a palindrome.
     * \*
     *
     * @param input The string to check.
     * @return true if the string is a palindrome, false otherwise.
     */
    public boolean isPalindrome(String input) {
        String lowercased = input.toLowerCase();
        Stack<Character> stack = new Stack<>();


        for (char c : lowercased.toCharArray()) {
            stack.push(c);
        }

        // Your code here: Push all characters of 'lowercased' onto the stack.

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        // Your code here: Pop all characters from the stack and append to 'reversed'.

        return lowercased.equals(reversed.toString()); // Placeholder: Compare 'lowercased' with the reversed string.
    }
    public static void main(String[] args) {
        PalindromeChecker palindromeChecker = new PalindromeChecker();
        String word1 = "Racecar";
        String word2 = "Level";
        String word3 = "Hello";
        System.out.println("Word: " + word1 + " -> Palindrome? " + palindromeChecker.isPalindrome(word1));
        System.out.println("Word: " + word2 + " -> Palindrome? " + palindromeChecker.isPalindrome(word2));
        System.out.println("Word: " + word3 + " -> Palindrome? " + palindromeChecker.isPalindrome(word3));
    }
}

