class Solution {
    public int minDistance(String word1, String word2) {
        int n1=word1.length(),n2=word2.length();
        int[][] dp=new int[n1+1][n2+1];
        for(int ind1=1;ind1<=n1;ind1++){
            for(int ind2=1;ind2<=n2;ind2++){
                if(word1.charAt(ind1-1)==word2.charAt(ind2-1)) dp[ind1][ind2]=dp[ind1-1][ind2-1]+1;
                else dp[ind1][ind2]= Math.max(dp[ind1-1][ind2],dp[ind1][ind2-1]);
            }
        }
        return n1-dp[n1][n2]+n2-dp[n1][n2];
    }
}