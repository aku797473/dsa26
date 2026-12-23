class Solution {
    public int lengthOfLastWord(String s) {
        int current = 0;
        int last = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                current++;          // build current word
                last = current;     // update last word length
            } else {
                current = 0;        // reset for next word
            }
        }
        return last;
    }
}
