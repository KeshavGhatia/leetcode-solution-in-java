class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n=obstacleGrid.length,m=obstacleGrid[0].length;
        int[][] dp=new int[n][m];
        dp[0][0]=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(obstacleGrid[i][j]==1){
                    dp[i][j]=0;
                    continue;
                }
                if(i-1>=0) dp[i][j]+=dp[i-1][j];
                if(j-1>=0) dp[i][j]+=dp[i][j-1];
            }
        }
        return dp[n-1][m-1];
        // for(int[] x : dp) Arrays.fill(x,-1);
        // return helper(n-1,m-1,obstacleGrid,dp);
    }
    // int helper(int row,int col,int[][] obstacleGrid,int[][] dp){
    //     if(row<0 || col<0) return 0;
    //     if(dp[row][col]!=-1) return dp[row][col];
    //     if(obstacleGrid[row][col]==1) return 0;
    //     if(row==0 && col==0) return 1;
    //     int up=helper(row-1,col,obstacleGrid,dp);
    //     int left=helper(row,col-1,obstacleGrid,dp);
    //     return dp[row][col]=left+up;
    // }
}