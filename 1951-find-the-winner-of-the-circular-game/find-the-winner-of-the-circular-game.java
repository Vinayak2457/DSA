class Solution {
    public int findTheWinner(int n, int k) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        return helper(n, k, dp) + 1;
    }

    public int helper(int n, int k, int[] dp) {

        if (n == 1) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        return dp[n] = (helper(n - 1, k, dp) + k) % n;
    }

}