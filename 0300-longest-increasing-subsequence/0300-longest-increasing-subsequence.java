class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        if(n==1) return 1;
        int[][] dp=new int[n][n+1];
        for(int[] i : dp) Arrays.fill(i,-1);
        int max=0;
        // for(int i=n;i>=2;i--) max=Math.max(max,helper(i-2,i-1,nums,dp)+1);
        // return max;
        return helper(n-1,n,nums,dp);
    }
    int helper(int ind,int prev,int[] nums,int[][] dp){
        if(ind==0) return (prev==nums.length || nums[ind]<nums[prev]) ? 1 : 0;
        if(dp[ind][prev]!=-1) return dp[ind][prev];
        int pick=0;
        if(prev==nums.length || nums[prev]>nums[ind]) pick=helper(ind-1,ind,nums,dp)+1;
        int not_pick=helper(ind-1,prev,nums,dp);
        return dp[ind][prev]=Math.max(pick,not_pick);
    }
}