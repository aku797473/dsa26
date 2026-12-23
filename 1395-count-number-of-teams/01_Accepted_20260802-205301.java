class Solution {
    public int numTeams(int[] rating) {
        int n = rating.length;
        int ans = 0;

        for (int j = 0; j < n; j++) {
            int leftLess = 0;
            int leftGreater = 0;
            int rightLess = 0;
            int rightGreater = 0;

            // Count on the left
            for (int i = 0; i < j; i++) {
                if (rating[i] < rating[j]) {
                    leftLess++;
                } else if (rating[i] > rating[j]) {
                    leftGreater++;
                }
            }

            // Count on the right
            for (int k = j + 1; k < n; k++) {
                if (rating[k] < rating[j]) {
                    rightLess++;
                } else if (rating[k] > rating[j]) {
                    rightGreater++;
                }
            }

            ans += leftLess * rightGreater;
            ans += leftGreater * rightLess;
        }

        return ans;
    }
}