class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;

        for (int i = 0; i < timeSeries.length; i++) {
            
            
            if (i == timeSeries.length - 1) {
                total += duration;
            } else {
                int diff = timeSeries[i + 1] - timeSeries[i];

            
                total += Math.min(duration, diff);
            }
        }

        return total;
    }
}