class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp=new int[m][n];
        for(int[] x : dp) Arrays.fill(x,-1);
        return helper(m-1,n-1,dp);
    }
    int helper(int row,int col,int[][] dp){
        if(row<0 || col<0) return 0;
        if(row==0 && col==0) return 1;
        if(dp[row][col]!=-1) return dp[row][col];
        int up=helper(row-1,col,dp);
        int left=helper(row,col-1,dp);
        return dp[row][col]=left+up;
    }
}