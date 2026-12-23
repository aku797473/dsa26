class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {   // change <= to <
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;   // go right (increasing)
            } else {
                right = mid;      // go left (decreasing)
            }
        }
        return left;   // peak index
    }
}
