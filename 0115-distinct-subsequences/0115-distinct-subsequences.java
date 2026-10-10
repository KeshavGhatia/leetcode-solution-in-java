class Solution {
    public int numDistinct(String s, String t) {
        int n1=s.length(),n2=t.length(),cnt=0;
        int[][] dp=new int[n1+1][n2+1];
        for(int i=0;i<=n1;i++) dp[i][0]=1;
        for(int ind1=1;ind1<=n1;ind1++){
            for(int ind2=1;ind2<=n2;ind2++){
                int match=0,not_match=0;
                if(s.charAt(ind1-1)==t.charAt(ind2-1)) match=dp[ind1-1][ind2-1]+dp[ind1-1][ind2];
                else not_match=dp[ind1-1][ind2];
                dp[ind1][ind2]=match+not_match;
            }
        }
        return dp[n1][n2];
        // for(int[] i : dp) Arrays.fill(i,-1);
        // return helper(n1-1,n2-1,s,t,dp);
    }
    // int helper(int ind1,int ind2,String s,String t,int[][] dp){
    //     if(ind2<0 || ind1<0) return ind2<0 ? 1 : 0;
    //     if(dp[ind1][ind2]!=-1) return dp[ind1][ind2];
    //     int match=0,not_match=0;
    //     if(s.charAt(ind1)==t.charAt(ind2)) match=helper(ind1-1,ind2-1,s,t,dp)+helper(ind1-1,ind2,s,t,dp);
    //     else not_match=helper(ind1-1,ind2,s,t,dp);
    //     return dp[ind1][ind2]=match+not_match;
    // }
}