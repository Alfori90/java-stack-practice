import java.util.Stack;

class PathSimplifier {
    /**
     * TO-DO: Simplify a Unix-style file path.
     * For example, "/a/./b/../../c/" should become "/c".
     * And "/../" should become "/".
     * \*
     *
     * @param path The absolute path string.
     * @return The simplified canonical path.
     */
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] components = path.split("/");

        for (String component : components) {
            if (component.equals("") || component.equals(".")) {
                continue;
            }
            else if (component.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            else {
                stack.push(component);
            }
        }

        // Your code here:
        // Iterate through the 'components'.
        // Use if/else if to handle "..", ".", and regular directory names.

        if (stack.isEmpty()) {
            return "/";
        }

            StringBuilder simplifiedPath = new StringBuilder();
            for (String dir : stack) {
                simplifiedPath.append("/").append(dir);
            }
            return simplifiedPath.toString();


            // Your code here:
            // Use a StringBuilder to join the elements in the stack
            // to form the final path string (e.g., "/dir1/dir2").

            // Placeholder
        }


    public static void main(String[] args) {
        PathSimplifier simplifier = new PathSimplifier();
        // Example paths to test
        String[] testPaths = {
                "/a/./b/../../c/",
                "/../",
                "/home/",
                "/home//foo/",
                "/a/b/c/../../"
        };
        for (String path : testPaths) {
            String simplified = simplifier.simplifyPath(path);
            System.out.println("Original: " + path + " -> Simplified: " + simplified);
        }
    }
}


