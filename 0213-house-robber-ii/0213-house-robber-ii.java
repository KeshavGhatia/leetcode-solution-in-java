class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int[] dp=new int[n];
        int[] dpp=new int[n];
        int first=0,sec=0,k=0,j=0;

        for(int i=0;i<n;i++){
            if(i!=0) dp[k++]=nums[i];
            if(i!=n-1) dpp[j++]=nums[i];
        }
        first=helper(nums,dp);
        sec=helper(nums,dpp);
        return Math.max(first,sec);
    }
    int helper(int[] nums,int[] x){
        int n=x.length-1;
        int prev=x[0],prevv=0;
        for(int i=1;i<n;i++){
            int pick=x[i]+(i-2<0 ? 0 : prevv);
            int not_pick=prev;
            prevv=prev;
            prev=Math.max(pick,not_pick);
        }
        return prev;
    }
}