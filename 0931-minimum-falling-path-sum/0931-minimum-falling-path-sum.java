class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length,min=Integer.MAX_VALUE;
        int[][] dp=new int[n][n];
        for(int[] x : dp) Arrays.fill(x,Integer.MAX_VALUE);
        for(int i=0;i<n;i++) min=Math.min(helper(n-1,i,matrix,dp),min);
        return min;
    }
    int helper(int row,int col,int[][] matrix,int[][] dp){
        if(row<0 || col<0 || col>=matrix.length) return Integer.MAX_VALUE;
        if(row==0) return matrix[row][col];
        if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];
        int left_up=helper(row-1,col-1,matrix,dp);
        int up=helper(row-1,col,matrix,dp);
        int right_up=helper(row-1,col+1,matrix,dp);
        return dp[row][col]=Math.min(left_up,Math.min(up,right_up))+matrix[row][col];
    }
}