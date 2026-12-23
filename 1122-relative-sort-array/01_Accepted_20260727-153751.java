import java.util.*;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of arr1 elements
        for (int num : arr1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int index = 0;

        // Place elements according to arr2 order
        for (int num : arr2) {
            while (map.get(num) > 0) {
                arr1[index++] = num;
                map.put(num, map.get(num) - 1);
            }
            map.remove(num);
        }

        // Remaining elements
        ArrayList<Integer> remaining = new ArrayList<>();

        for (int key : map.keySet()) {
            while (map.get(key) > 0) {
                remaining.add(key);
                map.put(key, map.get(key) - 1);
            }
        }

        // Sort remaining elements
        Collections.sort(remaining);

        // Add remaining elements to arr1
        for (int num : remaining) {
            arr1[index++] = num;
        }

        return arr1;
    }
}