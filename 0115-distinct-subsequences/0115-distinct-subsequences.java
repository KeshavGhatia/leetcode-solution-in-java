class Solution {
    public int numDistinct(String s, String t) {
        int n=s.length(),m=t.length();
        int[][] dp=new int[n][m];
        for(int[] i : dp){
            Arrays.fill(i,-1);
        }
        return helper(dp,0,0,s,t);
    }
    public int helper(int[][] dp,int sind,int tind,String s,String t){
        if(tind>=t.length()) return 1;
        if(sind>=s.length()) return 0;
        if(dp[sind][tind]!=-1) return dp[sind][tind];
        int ans=helper(dp,sind+1,tind,s,t);
        if(s.charAt(sind)==t.charAt(tind)){
            ans+=helper(dp,sind+1,tind+1,s,t);
        }
        dp[sind][tind]=ans;
        return ans;
    }
}