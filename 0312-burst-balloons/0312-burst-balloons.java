class Solution {
    public int maxCoins(int[] nums1) {
        int n=nums1.length;
        int[] nums=new int[n+2];
        nums[0]=nums[n+1]=1;
        for(int i=0;i<n;i++) nums[i+1]=nums1[i];
        int[][] dp=new int[n+2][n+2];
        for(int i=n;i>0;i--){
            for(int j=i;j<=n;j++){
                if(i>j) continue;
                int max=Integer.MIN_VALUE,res=0;
                for(int k=i;k<=j;k++){
                    res=(i-1>=0 ? nums[i-1] : 1)*nums[k]*(j+1<nums.length-1 ? nums[j+1] : 1)+dp[i][k-1]+dp[k+1][j];
                    max=Math.max(max,res);
                }
                dp[i][j]=max;
            }
        }
        return dp[1][n];
        // for(int[] i : dp) Arrays.fill(i,-1);
        // return helper(0,n-1,nums,dp);
    }
    // int helper(int i,int j,int[] nums,int[][] dp){
    //     if(i>j) return 0;
    //     if(dp[i][j]!=-1) return dp[i][j];
    //     int max=Integer.MIN_VALUE,res=0;
    //     for(int k=i;k<=j;k++){
    //         res=(i-1>=0 ? nums[i-1] : 1)*nums[k]*(j+1<nums.length ? nums[j+1] : 1)+helper(i,k-1,nums,dp)+helper(k+1,j,nums,dp);
    //         max=Math.max(max,res);
    //     }
    //     return dp[i][j]=max;
    // }
}