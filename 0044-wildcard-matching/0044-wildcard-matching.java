class Solution {
    public boolean isMatch(String s, String p) {
        int n1=s.length(),n2=p.length();
        int[][] dp=new int[n1+1][n2+1];
        for(int[] i : dp) Arrays.fill(i,-1);
        return helper(n1,n2,s,p,dp);
    }
    boolean helper(int ind1,int ind2,String s,String p,int[][] dp){
        if(ind1==0 || ind2==0){
            if(ind1==0 && ind2==0) return true;
            if(ind1==0){
                while(ind2!=0 && p.charAt(ind2-1)=='*') ind2--; 
                return ind2==0 ? true : false;
            }
            return false;
        }
        if(dp[ind1][ind2]!=-1) return dp[ind1][ind2]==0 ? false : true;
        boolean match=false,not_match=false;
        if(s.charAt(ind1-1)==p.charAt(ind2-1) || p.charAt(ind2-1)=='?') match=helper(ind1-1,ind2-1,s,p,dp);
        else if(p.charAt(ind2-1)=='*'){
            not_match=helper(ind1-1,ind2-1,s,p,dp) || helper(ind1,ind2-1,s,p,dp) || helper(ind1-1,ind2,s,p,dp);
        }
        dp[ind1][ind2]=(match || not_match)==true ? 1 : 0;
        return match || not_match;
    }
}