import java.util.Stack;

class StackManipulator {
    /**
     * TO-DO: Remove and return the element at the bottom of the stack.
     * The rest of the elements must be put back in their original order.
     * \*
     *
     * @param stack The stack to modify.
     * @return The integer element from the bottom of the stack.
     */
    public Integer removeBottomElement(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return null;
        }

        Stack<Integer> tempStack = new Stack<>();
        while (!stack.isEmpty()){
            tempStack.push(stack.pop());
        }


        // Your code here: Move elements from 'stack' to 'tempStack'.

        Integer bottomElement = null; // Placeholder for the element to remove.
        bottomElement = tempStack.pop();
        while (!tempStack.isEmpty()){
            stack.push(tempStack.pop());
        }
        // Your code here: Pop the bottom element from 'tempStack'.

        // Your code here: Move elements back from 'tempStack' to 'stack'.

        return bottomElement;
    }
    public static void main(String[] args) {
        StackManipulator sm = new StackManipulator();
        Stack<Integer> stack = new Stack<>();

        // Add some elements
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Original stack: " + stack);

        // Call the method
        Integer bottom = sm.removeBottomElement(stack);

        System.out.println("Removed bottom element: " + bottom);
        System.out.println("Stack after removal: " + stack);
    }
}
