class Solution {
    public boolean checkValidString(String s) {

        int minOpen = 0;
        int maxOpen = 0;

        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                minOpen++;
                maxOpen++;
            }

            else if (ch == ')') {
                minOpen--;
                maxOpen--;
            }

            else { // '*'
                minOpen--;  // * ko ')' maan lo
                maxOpen++;  // * ko '(' maan lo
            }

            // Maximum possible opening brackets negative
            if (maxOpen < 0) {
                return false;
            }

            // Minimum negative nahi ho sakta
            minOpen = Math.max(0, minOpen);
        }

        return minOpen == 0;
    }
}