class Solution {
    public String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();

        String[] arr = path.split("/");

        for (String str : arr) {

            // Ignore empty and current directory
            if (str.equals("") || str.equals(".")) {
                continue;
            }

            // Go one directory back
            else if (str.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // Valid folder name
            else {
                stack.push(str);
            }
        }

        // Build final path
        StringBuilder ans = new StringBuilder();

        for (String dir : stack) {
            ans.append("/");
            ans.append(dir);
        }

        // If stack empty return root "/"
        return ans.length() == 0 ? "/" : ans.toString();
    }
}