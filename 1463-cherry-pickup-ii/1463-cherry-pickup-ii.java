class Solution {
    public int cherryPickup(int[][] grid) {
        int n=grid.length,m=grid[0].length;
        int[][][] dp=new int[n][m][m];
        for(int[][] x : dp){
            for(int[] y : x) Arrays.fill(y,-1);
        }
        return helper(0,0,grid[0].length-1,grid,dp);
    }
    int helper(int i,int j1,int j2,int[][] grid,int[][][] dp){
        if(j1<0 || j1>=grid[0].length || j2<0 || j2>=grid[0].length) return Integer.MIN_VALUE;
        if(i==grid.length-1){
            if(j1==j2) return grid[i][j1];
            return grid[i][j1]+grid[i][j2];
        }
        if(dp[i][j1][j2]!=-1) return dp[i][j1][j2];
        int max=Integer.MIN_VALUE;
        for(int x=-1;x<=1;x++){
            for(int y=-1;y<=1;y++){
                if(j1==j2) max=Math.max(max,grid[i][j1]+helper(i+1,j1+x,j2+y,grid,dp));
                else max=Math.max(max,grid[i][j1]+grid[i][j2]+helper(i+1,j1+x,j2+y,grid,dp));
            }
        }
        return dp[i][j1][j2]=max;
    }
}