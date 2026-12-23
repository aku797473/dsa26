class Solution {
    public int distributeCandies(int[] candyType) {
        java.util.Set<Integer> set = new java.util.HashSet<>();

        for (int candy : candyType) {
            set.add(candy);
        }

        return Math.min(set.size(), candyType.length / 2);
    }
}
