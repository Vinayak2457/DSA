class Solution {
    public int rob(int[] nums) {

        int n = nums.length;
        int [] dp1=new int[n+1];
        int [] dp2=new int[n+1];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        if(n == 1) return nums[0];

        int case1 = helper(nums, n-2, 0,dp1);
        int case2 = helper(nums, n-1, 1,dp2);

        // return Math.max(dp1[n-2],dp2[n-1]);
        return Math.max(case1, case2);
    }

    public int helper(int[] nums, int index, int start,int[] dp) {

        if(index < start) return 0;
        if(dp[index]!=-1) return dp[index];
        int take = nums[index] +
                   helper(nums, index-2, start,dp);
          
        int nottake = helper(nums, index-1, start,dp);

        return dp[index]=Math.max(take, nottake);
    }
}