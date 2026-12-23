class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int[] dp = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i - 1]; // don't take a palindrome ending here
            
            // Only need to check the two minimal lengths: k and k+1
            for (int len = k; len <= k + 1; len++) {
                int start = i - len;
                if (start >= 0 && isPalindrome(s, start, i - 1)) {
                    dp[i] = Math.max(dp[i], dp[start] + 1);
                }
            }
        }
        
        return dp[n];
    }
    
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}