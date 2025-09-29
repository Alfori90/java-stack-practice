import java.util.Stack;

class StackSorter {
    /**
     * TO-DO: Sort the given stack so that the smallest element is at the top.
     * You may use a temporary stack, but no other data structures.
     * \*
     *
     * @param stack The stack of integers to be sorted.
     */
    public void sortStack(Stack<Integer> stack) {
        Stack<Integer> sortedStack = new Stack<>();
        while (!stack.isEmpty()) {
            int temp = stack.pop();


            while (!sortedStack.isEmpty() && sortedStack.peek() > temp) {
                stack.push(sortedStack.pop());
            }


            sortedStack.push(temp);
        }


        while (!sortedStack.isEmpty()) {
            stack.push(sortedStack.pop());
        }





        // Your code here.
        // While the original stack is not empty...
        // Pop an element.
        // While the sorted stack is not empty and its top is smaller than the element...
        // Move elements from sorted back to original.
        // Push the element to the sorted stack.

        // After the main loop, copy the sorted stack back to the original stack.
    }

    public static void main(String[] args) {
        StackSorter sorter = new StackSorter();
        Stack<Integer> stack = new Stack<>();
        // Push some unsorted elements
        stack.push(34);
        stack.push(3);
        stack.push(31);
        stack.push(98);
        stack.push(92);
        stack.push(23);
        System.out.println("Original stack: " + stack);
        sorter.sortStack(stack);
        System.out.println("Sorted stack (smallest at top): " + stack);
    }
}

