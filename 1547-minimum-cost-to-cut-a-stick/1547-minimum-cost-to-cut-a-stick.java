class Solution {
    public int minCost(int n, int[] cuts) {
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        int[] P=new int[cuts.length+2];
        int m=P.length;
        int[][] dp=new int[m][m];
        for(int[] i : dp) Arrays.fill(i,-1);
        Arrays.sort(cuts);
        P[cuts.length+1]=n;
        for(int i=0;i<cuts.length;i++) P[i+1]=cuts[i];
        return helper(0,P.length-1,P,dp);
    }
    int helper(int i,int j,int[] P,int[][] dp){
        if(j-i<=1) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int res=Integer.MAX_VALUE;
        for(int k=i+1;k<j;k++){
            res=Math.min(res,helper(i,k,P,dp)+helper(k,j,P,dp));
        }
        return dp[i][j]=P[j]-P[i]+res;
    }
}