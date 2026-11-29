
class Solution {

    public int findTargetSumWays(int[] nums, int target) {
        return check(nums, target, 0, 0);
    }

    public int check(int[] nums, int target, int sum, int index) {

    
        if(index == nums.length) {
            if(sum == target) {
                return 1;
            }
            return 0;
        }

       
        int plus = check(nums, target,
                         sum + nums[index], index + 1);

        int minus = check(nums, target,
                          sum - nums[index], index + 1);

        return plus + minus;
    }
}
