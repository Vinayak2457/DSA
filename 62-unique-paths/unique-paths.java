class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        for(int i = m-2; i >= 0; i--) {
            for(int j = n-2; j >= 0; j--) {
                 dp[j] = dp[j] + dp[j+1];
            }
        }return dp[0];
    // public int helper(int m,int n,int r,int c, int[][] dp){
    //     if(r>=m || r<0 || c>=n ||c<0) return 0;
    //     if(r==m-1 && c==n-1){
    //         return 1;
    //     }
    //     if(dp[r][c]!=-1) return dp[r][c];
    //     int right=helper(m,n,r,c+1,dp);
    //     int down=helper(m,n,r+1,c,dp);
    //     return dp[r][c]=right+down;
    // }
}}