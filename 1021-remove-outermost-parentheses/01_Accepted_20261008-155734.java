import java.util.*;

class Solution {
    public String removeOuterParentheses(String s) {

        Stack<Character> stack = new Stack<>();
        StringBuilder ans = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (ch == '(') {

                // Agar stack empty nahi hai,
                // to ye outermost '(' nahi hai
                if (!stack.isEmpty()) {
                    ans.append(ch);
                }

                stack.push(ch);
            }

            else {

                stack.pop();

                // Agar stack abhi empty nahi hai,
                // to ye outermost ')' nahi hai
                if (!stack.isEmpty()) {
                    ans.append(ch);
                }
            }
        }

        return ans.toString();
    }
}