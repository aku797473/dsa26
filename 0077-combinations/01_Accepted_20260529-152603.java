class Solution {

    List<List<Integer>> result = new ArrayList<>();
    List<Integer> path = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {

        backtrack(1, n, k);

        return result;
    }

    private void backtrack(int start, int n, int k) {

        if (path.size() == k) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int num = start; num <= n; num++) {

            path.add(num);

            backtrack(num + 1, n, k);

            path.remove(path.size() - 1);
        }
    }
}