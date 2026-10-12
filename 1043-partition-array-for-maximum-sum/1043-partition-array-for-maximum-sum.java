class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n=arr.length;
        int[][] dp =new int[n][n];
        for(int[] i: dp) Arrays.fill(i, -1);
        return helper(0,n-1, arr, k, dp);
    }
    int helper(int i, int j, int[] arr, int k, int[][] dp){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int res=0,max=Integer.MIN_VALUE;
        for(int x=i;x<i+k && x<=j;x++){
            max=Math.max(max, arr[x]);
            res=Math.max(res, max*(x-i+1)+helper(x+1, j, arr, k, dp));
       }
       return dp[i][j]=res;
    }
}