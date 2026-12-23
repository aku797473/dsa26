import java.util.*;

class Solution {

    Set<String> ans = new HashSet<>();

    public List<String> removeInvalidParentheses(String s) {

        int left = 0;
        int right = 0;

        // Find minimum number of invalid '(' and ')'
        for (char c : s.toCharArray()) {

            if (c == '(') {
                left++;
            } 
            else if (c == ')') {

                if (left > 0) {
                    left--;
                } else {
                    right++;
                }
            }
        }

        backtrack(s, 0, 0, left, right, new StringBuilder());

        return new ArrayList<>(ans);
    }

    void backtrack(String s, int index, int balance,
                   int leftRemove, int rightRemove,
                   StringBuilder path) {

        // Invalid
        if (balance < 0) {
            return;
        }

        // End of string
        if (index == s.length()) {

            if (balance == 0 &&
                leftRemove == 0 &&
                rightRemove == 0) {

                ans.add(path.toString());
            }

            return;
        }

        char c = s.charAt(index);

        // Parentheses
        if (c == '(') {

            // Option 1: Remove '('
            if (leftRemove > 0) {
                backtrack(
                    s,
                    index + 1,
                    balance,
                    leftRemove - 1,
                    rightRemove,
                    path
                );
            }

            // Option 2: Keep '('
            path.append(c);

            backtrack(
                s,
                index + 1,
                balance + 1,
                leftRemove,
                rightRemove,
                path
            );

            path.deleteCharAt(path.length() - 1);
        }

        else if (c == ')') {

            // Option 1: Remove ')'
            if (rightRemove > 0) {
                backtrack(
                    s,
                    index + 1,
                    balance,
                    leftRemove,
                    rightRemove - 1,
                    path
                );
            }

            // Option 2: Keep ')'
            if (balance > 0) {

                path.append(c);

                backtrack(
                    s,
                    index + 1,
                    balance - 1,
                    leftRemove,
                    rightRemove,
                    path
                );

                path.deleteCharAt(path.length() - 1);
            }
        }

        else {
            // Letter → always keep
            path.append(c);

            backtrack(
                s,
                index + 1,
                balance,
                leftRemove,
                rightRemove,
                path
            );

            path.deleteCharAt(path.length() - 1);
        }
    }
}