class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        int[] cnt=new int[n];
        
        for(int i=0;i<n;i++){
            dp[i]=1;
            cnt[i]=1;
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j] && dp[i]<dp[j]+1){
                    dp[i]=dp[j]+1;
                    cnt[i]=cnt[j];
                }
                else if(nums[i]>nums[j] && dp[i]==dp[j]+1) cnt[i]+=cnt[j];
            }
        }
        int max=0,cntt=0;
        for(int i=0;i<n;i++){
            if(dp[i]>max){
                cntt=cnt[i];
                max=dp[i];
            }
            else if(dp[i]==max) cntt+=cnt[i];
        }
        return cntt;
    }
}