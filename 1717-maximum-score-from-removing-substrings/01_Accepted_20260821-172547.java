class Solution {
    public int maximumGain(String s, int x, int y) {
        int score = 0;

        // Make "ab" the higher-value pair
        if (x < y) {
            int temp = x;
            x = y;
            y = temp;

            s = swapChars(s);
        }

        StringBuilder stack = new StringBuilder();

        // Remove higher-value pair "ab"
        for (char ch : s.toCharArray()) {
            if (ch == 'b' && stack.length() > 0
                    && stack.charAt(stack.length() - 1) == 'a') {

                stack.deleteCharAt(stack.length() - 1);
                score += x;
            } else {
                stack.append(ch);
            }
        }

        // Remove lower-value pair "ba"
        StringBuilder stack2 = new StringBuilder();

        for (char ch : stack.toString().toCharArray()) {
            if (ch == 'a' && stack2.length() > 0
                    && stack2.charAt(stack2.length() - 1) == 'b') {

                stack2.deleteCharAt(stack2.length() - 1);
                score += y;
            } else {
                stack2.append(ch);
            }
        }

        return score;
    }

    private String swapChars(String s) {
        StringBuilder result = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (ch == 'a') {
                result.append('b');
            } else if (ch == 'b') {
                result.append('a');
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}