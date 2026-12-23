import java.util.Arrays;

class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people); // sort weights

        int left = 0;                      // lightest
        int right = people.length - 1;     // heaviest
        int boats = 0;

        while (left <= right) {
            // Try pairing lightest with heaviest
            if (people[left] + people[right] <= limit) {
                left++;   // pair them
            }
            right--;      // heaviest always boards a boat
            boats++;      // one boat used
        }

        return boats;
    }
}
