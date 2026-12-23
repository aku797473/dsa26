class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int ones = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') ones++;
        }

        String t = "1" + s + "1";
        int m = t.length();

        java.util.ArrayList<Integer> lens = new java.util.ArrayList<>();
        java.util.ArrayList<Character> type = new java.util.ArrayList<>();

        int i = 0;
        while (i < m) {
            char c = t.charAt(i);
            int j = i;
            while (j < m && t.charAt(j) == c) j++;
            type.add(c);
            lens.add(j - i);
            i = j;
        }

        int ans = ones;

        // Try removing every internal 1-block.
        for (int k = 1; k + 1 < lens.size(); k++) {
            if (type.get(k) != '1') continue;

            // Must be surrounded by 0-blocks.
            if (type.get(k - 1) == '0' && type.get(k + 1) == '0') {
                int mergedZeros = lens.get(k - 1) + lens.get(k) + lens.get(k + 1);

                // Ignore the two artificial '1's.
                int gain = mergedZeros - lens.get(k);
                ans = Math.max(ans, ones + gain);
            }
        }

        return ans;
    }
}