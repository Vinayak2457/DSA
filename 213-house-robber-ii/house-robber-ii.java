class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int prev11=nums[0];
        int prev12=0;
        int prev21=nums[1];
        int prev22=0;
        for(int i=1;i<n-1;i++){
            int take=nums[i];
            if(i>1) take+=prev12;
            int notake=prev11;
            int curr=Math.max(take,notake);
            prev12=prev11;
            prev11=curr;
        }
        for(int i=2;i<n;i++){
            int take=nums[i];
            if(i>1) take+=prev22;
            int notake=prev21;
            int curr=Math.max(take,notake);
            prev22=prev21;
            prev21=curr;
        }
        

        return Math.max(prev11,prev21);
    }

    
}