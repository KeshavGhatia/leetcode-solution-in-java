class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length,sum=0;
        for(int i=0;i<n;i++) sum+=nums[i];
        int[][] dp=new int[n][2*sum+1];
        for(int[] i : dp) Arrays.fill(i,-1);
        return helper(n-1,sum,sum-target,nums,dp);
    }
    int helper(int ind,int target,int tar,int[] nums,int[][] dp){
        if(ind==0) return ((target-nums[ind]==tar) ? 1 : 0) + ((target+nums[ind]==tar) ? 1 : 0);
        if(dp[ind][target]!=-1) return dp[ind][target];
        int pick_pos=helper(ind-1,target-nums[ind],tar,nums,dp);
        int pick_neg=helper(ind-1,target+nums[ind],tar,nums,dp);
        return dp[ind][target]=pick_pos+pick_neg;
    }
}