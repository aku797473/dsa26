class Solution {
    public void reverseString(char[] s) {
        int left = 0;                // pointer at start
        int right = s.length - 1;    // pointer at end
        
        while (left < right) {
            // swap characters
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            
            // move pointers inward
            left++;
            right--;
        }
    }
}
