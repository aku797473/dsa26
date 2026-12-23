class Solution {

    int[][] rects;
    long[] prefix;
    long total;
    Random random;

    public Solution(int[][] rects) {
        this.rects = rects;
        prefix = new long[rects.length];
        random = new Random();

        total = 0;

        for (int i = 0; i < rects.length; i++) {
            long width = rects[i][2] - rects[i][0] + 1;
            long height = rects[i][3] - rects[i][1] + 1;

            total += width * height;
            prefix[i] = total;
        }
    }

    public int[] pick() {
        long target = random.nextLong(total) + 1;

        int left = 0;
        int right = rects.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefix[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int[] r = rects[left];

        int x = r[0] + random.nextInt(r[2] - r[0] + 1);
        int y = r[1] + random.nextInt(r[3] - r[1] + 1);

        return new int[]{x, y};
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(rects);
 * int[] param_1 = obj.pick();
 */