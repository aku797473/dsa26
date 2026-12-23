class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {

        boolean[] used = new boolean[nums.length];

        backtrack(nums, new ArrayList<>(), used);

        return result;
    }

    private void backtrack(int[] nums, List<Integer> current, boolean[] used) {

        // permutation completed
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            // skip already used number
            if (used[i]) {
                continue;
            }

            // choose
            current.add(nums[i]);
            used[i] = true;

            // explore
            backtrack(nums, current, used);

            // backtrack (undo)
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}