class Solution {
    public int reverseDegree(String s) {
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int reverseAlphabetPosition = 'z' - s.charAt(i) + 1;
            int stringPosition = i + 1;

            sum += reverseAlphabetPosition * stringPosition;
        }

        return sum;
    }
}