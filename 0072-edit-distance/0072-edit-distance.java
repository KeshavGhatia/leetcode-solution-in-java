class Solution {
    public int minDistance(String word1, String word2) {
        int n1=word1.length(),n2=word2.length();
        int[][] dp=new int[n1+1][n2+1];
        for(int[] i : dp) Arrays.fill(i,-1);
        return helper(n1,n2,word1,word2,dp);
    }
    int helper(int ind1,int ind2,String word1,String word2,int[][] dp){
        if(ind1==0 || ind2==0){
            if(ind1==0 && ind2==0) return 0;
            else if(ind1==0) return ind2;
            else return ind1;
        }
        if(dp[ind1][ind2]!=-1) return dp[ind1][ind2];
        int match=Integer.MAX_VALUE,not_match=Integer.MAX_VALUE;
        if(word1.charAt(ind1-1)==word2.charAt(ind2-1)) match=helper(ind1-1,ind2-1,word1,word2,dp);
        else{
            not_match=1+Math.min(helper(ind1,ind2-1,word1,word2,dp),Math.min(helper(ind1-1,ind2,word1,word2,dp),helper(ind1-1,ind2-1,word1,word2,dp)));
        }
        return dp[ind1][ind2]=Math.min(match,not_match);
    }
}