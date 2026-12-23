import java.util.*;

class Solution {

    static class Pair implements Comparable<Pair> {
        long sum;
        int idx;

        Pair(long sum, int idx) {
            this.sum = sum;
            this.idx = idx;
        }

        @Override
        public int compareTo(Pair other) {
            if (this.sum != other.sum) {
                return Long.compare(this.sum, other.sum);
            }
            return Integer.compare(this.idx, other.idx);
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Pair)) return false;
            Pair p = (Pair) obj;
            return sum == p.sum && idx == p.idx;
        }

        @Override
        public int hashCode() {
            return Objects.hash(sum, idx);
        }
    }

    public int minimumPairRemoval(int[] nums) {
        int n = nums.length;
        long[] arr = new long[n];

        TreeSet<Pair> pairs = new TreeSet<>();
        TreeSet<Integer> indices = new TreeSet<>();

        int inversions = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
            indices.add(i);
        }

        for (int i = 0; i < n - 1; i++) {
            pairs.add(new Pair(arr[i] + arr[i + 1], i));
            if (arr[i] > arr[i + 1]) {
                inversions++;
            }
        }

        int ans = 0;

        while (inversions > 0) {
            ans++;

            Pair cur = pairs.pollFirst();
            long s = cur.sum;
            int i = cur.idx;

            int j = indices.higher(i);

            if (arr[i] > arr[j]) inversions--;

            Integer h = indices.lower(i);
            if (h != null) {
                if (arr[h] > arr[i]) inversions--;

                pairs.remove(new Pair(arr[h] + arr[i], h));

                if (arr[h] > s) inversions++;

                pairs.add(new Pair(arr[h] + s, h));
            }

            Integer k = indices.higher(j);
            if (k != null) {
                if (arr[j] > arr[k]) inversions--;

                pairs.remove(new Pair(arr[j] + arr[k], j));

                if (s > arr[k]) inversions++;

                pairs.add(new Pair(s + arr[k], i));
            }

            arr[i] = s;
            indices.remove(j);
        }

        return ans;
    }
}