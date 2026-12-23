class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> permuteUnique(int[] nums) {

        Arrays.sort(nums);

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

            // already used
            if (used[i]) {
                continue;
            }

            // skip duplicates
            if (i > 0 &&
                nums[i] == nums[i - 1] &&
                !used[i - 1]) {
                continue;
            }

            // choose
            current.add(nums[i]);
            used[i] = true;

            // explore
            backtrack(nums, current, used);

            // undo
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}