import java.util.Stack;

class TaskManager {
    /**
     * TO-DO: Create a string showing the task sequence from bottom to top.
     * For a stack with ["Task C", "Task B", "Task A"] (top to bottom),
     * the output should be "Task A -> Task B -> Task C".
     * \*
     *
     * @param tasks The stack of task strings.
     * @return A formatted string of tasks.
     */
    public String getTaskSequence(Stack<String> tasks) {
        if (tasks.isEmpty()) {
            return "";
        }

        Stack<String> reversedStack = new Stack<>();
        while (!tasks.isEmpty()) {
            reversedStack.push(tasks.pop());
        }
        // Your code here: move all elements from 'tasks' to 'reversedStack'.
        // This will leave 'tasks' empty.

        StringBuilder sequence = new StringBuilder();
        while (!reversedStack.isEmpty()) {
            String task = reversedStack.pop();
            sequence.append(task);

            if (!reversedStack.isEmpty()) {
                sequence.append(" -> ");
            }

            tasks.push(task);
        }
        // Your code here: pop from 'reversedStack' to build the string.
        // Don't forget to add " -> " between tasks but not at the end.
        // Finally, restore the original 'tasks' stack by moving elements back.

        return sequence.toString();
    }

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Stack<String> tasks = new Stack<>();
        // Push tasks (last in = top of the stack)
        tasks.push("Task C");
        tasks.push("Task B");
        tasks.push("Task A");
        // Show the task sequence from bottom to top
        String sequence = manager.getTaskSequence(tasks);
        System.out.println("Task sequence: " + sequence);
        // Verify that tasks stack is still intact
        System.out.println("Stack after method call: " + tasks);
    }
}

