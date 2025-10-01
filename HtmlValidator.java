import java.util.Stack;

class HtmlValidator {
    /**
     * TO-DO: Check if an array of HTML tags is well-formed.
     * \*
     *
     * @param tags An array of strings, where each string is a tag like "<html>" or "</html>".
     * @return true if the tags are properly nested and balanced, false otherwise.
     */
    public boolean isWellFormed(String[] tags) {
        Stack<String> tagStack = new Stack<>();

        for (String tag : tags) {
            if (tag.startsWith("</")) { // This is a closing tag

                String tagName = tag.substring(2,tag.length()-1);
               if(tagStack.isEmpty()){
                   return false;
               }

               String openTage = tagStack.pop();
               if(!openTage.equals(tagName)){
                   return false;
               }

                // Your code here:
                // 1. Get the tag name (e.g., "p" from "</p>").
                // 2. Check if the stack is empty. If so, return false.
                // 3. Pop from the stack and check if it matches the closing tag's name. If not, return false.

            }
            else { // This is an opening tag

                String tagName = tag.substring(1, tag.length() - 1);
                tagStack.push(tagName);

                // Your code here:
                // 1. Get the tag name (e.g., "html" from "<html>").
                // 2. Push the tag name onto the stack.
            }
        }

        // Your code here:
        // After checking all tags, what must be true about the stack
        // for the HTML to be considered well-formed?
        return tagStack.isEmpty(); // Placeholder
    }
    public static void main(String[] args) {
        HtmlValidator validator = new HtmlValidator();

        // Example 1: Well-formed HTML
        String[] tags1 = {"<html>", "<body>", "<p>", "</p>", "</body>", "</html>"};
        System.out.println("Example 1: " + validator.isWellFormed(tags1)); // true

        // Example 2: Missing closing tag
        String[] tags2 = {"<html>", "<body>", "<p>", "</body>", "</html>"};
        System.out.println("Example 2: " + validator.isWellFormed(tags2)); // false

        // Example 3: Wrong nesting
        String[] tags3 = {"<html>", "<body>", "<p>", "</body>", "</p>", "</html>"};
        System.out.println("Example 3: " + validator.isWellFormed(tags3)); // false

        // Example 4: Empty input
        String[] tags4 = {};
        System.out.println("Example 4: " + validator.isWellFormed(tags4)); // true (empty = well-formed)

        // Example 5: Single tag
        String[] tags5 = {"<html>", "</html>"};
        System.out.println("Example 5: " + validator.isWellFormed(tags5)); // true
    }
}

