import java.util.Stack;

class TextEditor {
    private StringBuilder content;
    private Stack<String> history;

    public TextEditor() {
        this.content = new StringBuilder();
        this.history = new Stack<>();
    }

    /**
     * TO-DO: Appends text to the current content.
     * Before changing the content, save the current state to the history stack.
     * \*
     *
     * @param text The text to append.
     */
    public void type(String text) {
        history.push(content.toString());
        this.content.append(text);
    }

    /**
     * Reverts the content to its state before the last 'type' operation.
     * If there is no history, the content should not change.
     */
    public void undo() {
        if (!history.isEmpty()) {
            String preContent = history.pop();
            content = new StringBuilder(preContent);
        }
    }

    public String getContent() {
        return content.toString();
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.type("Hello");
        System.out.println("After typing 'Hello': " + editor.getContent());
        editor.type(" World");
        System.out.println("After typing ' World': " + editor.getContent());
        editor.undo();
        System.out.println("After undo: " + editor.getContent());
        editor.undo();
        System.out.println("After second undo: " + editor.getContent());
    }
}


