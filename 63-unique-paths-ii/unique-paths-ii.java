class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int[][] dp = new int[m+1][n+1];

        if(obstacleGrid[m-1][n-1] == 1) return 0;

        dp[m-1][n-1] = 1;

        for(int r = m-1; r >= 0; r--) {

            for(int c = n-1; c >= 0; c--) {

                if(obstacleGrid[r][c] == 1) {
                    dp[r][c] = 0;
                    continue;
                }

                if(r == m-1 && c == n-1) {
                    continue;
                }

                dp[r][c] = dp[r][c+1] + dp[r+1][c];
            }
        }

        return dp[0][0];
    }
}

    // public int helper(int m, int n, int r, int c, int[][] obstacleGrid,int[][] dp) {

    //     if(r >= m || c >= n) return 0;

    //     if(obstacleGrid[r][c] == 1) return 0;

    //     if(r == m-1 && c == n-1) {
    //         return 1;
    //     }
    //     if(dp[r][c]!=-1) return dp[r][c];

    //     int right = helper(m, n, r, c+1, obstacleGrid,dp);
    //     int down = helper(m, n, r+1, c, obstacleGrid,dp);

    //     return dp[r][c]=right + down;
    // }
