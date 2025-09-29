import java.util.Stack;

class BracketChecker {
    /**
     * TO-DO: Refactor this method to remove its dependency on the three helper methods
     * (isOpening, isClosing, isMatchingPair) by inlining their logic.
     */
    public boolean isBalancedRefactored(String expr) {
        Stack<Character> stack = new Stack<>();
        for (char c : expr.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
                // Your code here for handling opening brackets
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    return false;
                }
                // Your code here for handling closing brackets
                // It should check if the stack is empty and if the popped element matches.
                // If not, return false immediately.
            }
        }
        return stack.isEmpty();
    }


    public static void main(String[] args) {
        // Test BracketChecker
        BracketChecker bracketChecker = new BracketChecker();
        String expr1 = "{[()]}";   // balanced
        String expr2 = "{[(])}";   // not balanced
        String expr3 = "((()))";   // balanced
        System.out.println("Expression: " + expr1 + " -> " + bracketChecker.isBalancedRefactored(expr1));
        System.out.println("Expression: " + expr2 + " -> " + bracketChecker.isBalancedRefactored(expr2));
        System.out.println("Expression: " + expr3 + " -> " + bracketChecker.isBalancedRefactored(expr3));
    }
}

