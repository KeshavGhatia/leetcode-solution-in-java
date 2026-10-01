class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][] dp=new int[n+1][2];
        for(int ind=n-1;ind>=0;ind--){
                dp[ind][1]=Math.max(dp[ind+1][0]-prices[ind],dp[ind+1][1]);
                dp[ind][0]=Math.max(((ind+2)<n ? dp[ind+2][1] : 0 )+prices[ind],dp[ind+1][0]);
        }
        return dp[0][1];
    }
}