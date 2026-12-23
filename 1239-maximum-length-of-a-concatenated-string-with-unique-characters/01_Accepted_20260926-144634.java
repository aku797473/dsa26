class Solution {

    int ans = 0;

    public int maxLength(List<String> arr) {
        backtrack(arr, 0, "");
        return ans;
    }

    void backtrack(List<String> arr, int index, String current) {

        // Current answer update
        ans = Math.max(ans, current.length());

        for (int i = index; i < arr.size(); i++) {

            String s = arr.get(i);

            // Check whether s can be added
            if (isUnique(current, s)) {

                backtrack(arr, i + 1, current + s);
            }
        }
    }

    boolean isUnique(String current, String s) {

        int[] freq = new int[26];

        // Characters already present
        for (char ch : current.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Characters of new string
        for (char ch : s.toCharArray()) {

            if (freq[ch - 'a'] > 0) {
                return false;
            }

            freq[ch - 'a']++;
        }

        return true;
    }
}