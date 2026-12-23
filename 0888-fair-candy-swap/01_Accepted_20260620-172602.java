import java.util.*;

class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int sumA = 0, sumB = 0;

        for (int x : aliceSizes) sumA += x;
        for (int x : bobSizes) sumB += x;

        int diff = (sumA - sumB) / 2;

        Set<Integer> setA = new HashSet<>();
        for (int x : aliceSizes) {
            setA.add(x);
        }

        for (int y : bobSizes) {
            int x = y + diff;
            if (setA.contains(x)) {
                return new int[]{x, y};
            }
        }

        return new int[]{};
    }
}