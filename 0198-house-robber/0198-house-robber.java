class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        // dp[0]=nums[0];
        int prev=nums[0];
        int prevv=0;
        for(int i=1;i<n;i++){
            int take=nums[i]+((i-2)<0? 0 : prevv);
            int not_take=prev;
            prevv=prev;
            prev=Math.max(take,not_take);
        }
        return prev;
        // return helper(n-1,nums,dp);
    }
    // int helper(int ind,int[] nums,int[] dp){
    //     if(ind<0) return 0;
    //     if(dp[ind]!=-1) return dp[ind];
    //     return dp[ind]=Math.max(helper(ind-1,nums,dp),helper(ind-2,nums,dp)+nums[ind]);
    // }
}