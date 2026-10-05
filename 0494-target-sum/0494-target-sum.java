class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        
        int n=nums.length;
        return helper(n-1,target,nums);
    }
    int helper(int ind,int target,int[] nums){
        if(ind==0) return ((target-nums[ind]==0) ? 1 : 0) + ((target+nums[ind]==0) ? 1 : 0);
        int pick_pos=helper(ind-1,target-nums[ind],nums);
        int pick_neg=helper(ind-1,target+nums[ind],nums);
        return pick_pos+pick_neg;
    }
}