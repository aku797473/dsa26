class Solution {
    public int shipWithinDays(int[] weights, int D) {
        int low = 0, high = 0;

        for (int w : weights) {
            low = Math.max(low, w); // max weight
            high += w;              // total sum
        }

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canShip(weights, D, mid)) {
                ans = mid;
                high = mid - 1; // try smaller capacity
            } else {
                low = mid + 1;  // increase capacity
            }
        }

        return ans;
    }

    private boolean canShip(int[] weights, int D, int capacity) {
        int days = 1;
        int load = 0;

        for (int w : weights) {
            if (load + w > capacity) {
                days++;
                load = 0;
            }
            load += w;
        }

        return days <= D;
    }
}