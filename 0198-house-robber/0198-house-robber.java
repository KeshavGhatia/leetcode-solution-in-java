class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return helper(n-1,nums,dp);
    }
    int helper(int ind,int[] nums,int[] dp){
        if(ind<0) return 0;
        if(dp[ind]!=-1) return dp[ind];
        return dp[ind]=Math.max(helper(ind-1,nums,dp),helper(ind-2,nums,dp)+nums[ind]);
    }
}