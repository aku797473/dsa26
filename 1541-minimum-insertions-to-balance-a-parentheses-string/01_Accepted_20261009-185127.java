
class Solution {
    public int minInsertions(String s) {
        int balance = 0;
        int insertions = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                balance++;
            } else {
                if (i + 1 < s.length() && s.charAt(i + 1) == ')') {
                    i++;
                } else {
                    insertions++;
                }

                if (balance > 0) {
                    balance--;
                } else {
                    insertions++;
                }
            }
        }

        return insertions + balance * 2;
    }
}
