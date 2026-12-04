class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(ans, 1, k, n, new ArrayList<>());
        return ans;
    }

    public void helper(List<List<Integer>> ans, int i, int k,
                       int n, List<Integer> curr) {

        if (n == 0 && curr.size() == k) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if (i > 9 || n < 0 || curr.size() >= k) {
            return;
        }

        // Pick
        curr.add(i);
        helper(ans, i + 1, k, n - i, curr);

        // Backtrack
        curr.remove(curr.size() - 1);

        // Not pick
        helper(ans, i + 1, k, n, curr);
    }
}