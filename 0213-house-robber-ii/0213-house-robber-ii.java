class Solution {
    int end=1;
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        int first=helper(n-1,nums,dp);
        end=0;
        Arrays.fill(dp,-1);
        int sec=helper(n-2,nums,dp);
        return Math.max(first,sec);
    }
    int helper(int ind,int[] nums,int[] dp){
        if(end==1){
            if(ind==1) return nums[1];
            if(ind==0) return 0;
        }
        else{
            if(ind==0) return nums[0];
        }
        if(ind<0) return 0;
        if(dp[ind]!=-1) return dp[ind];
        int pick=helper(ind-2,nums,dp)+nums[ind];
        int not_pick=helper(ind-1,nums,dp);
        return dp[ind]=Math.max(pick,not_pick);
    }
}