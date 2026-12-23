

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<List<Integer>>> dp = new ArrayList<>();

        // initialize dp table
        for (int i = 0; i <= target; i++) {
            dp.add(new ArrayList<>());
        }

        // base case: sum = 0 → one empty combination
        dp.get(0).add(new ArrayList<>());

        for (int num : candidates) {
            for (int t = num; t <= target; t++) {

                for (List<Integer> prev : dp.get(t - num)) {
                    List<Integer> newList = new ArrayList<>(prev);
                    newList.add(num);
                    dp.get(t).add(newList);
                }
            }
        }

        return dp.get(target);
    }
}