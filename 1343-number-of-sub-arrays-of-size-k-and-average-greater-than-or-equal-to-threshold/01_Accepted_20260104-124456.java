class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int count = 0;
        int windowSum = 0;
        int target = threshold * k;


        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        if (windowSum >= target) {
            count++;
        }

        
        for (int i = k; i < n; i++) {
            windowSum += arr[i];        
            windowSum -= arr[i - k];   

            if (windowSum >= target) {
                count++;
            }
        }

        return count;
    }
}
