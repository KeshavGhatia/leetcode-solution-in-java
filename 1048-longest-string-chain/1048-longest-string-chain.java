class Solution {
    public int longestStrChain(String[] words) {
        int n=words.length;
        Arrays.sort(words,(a,b)->a.length()-b.length());
        // int[][] dp=new int[n][n+1];
        // for(int[] i : dp) Arrays.fill(i,-1);
        // return helper(0,-1,words,dp);
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        for(int i=1;i<n;i++){
            int max=0;
            for(int j=i-1;j>=0;j--){
                if(check(i,j,words)) max=Math.max(dp[j],max);
            }
            dp[i]+=max;
        }
        int maxi=0;
        for(int i=0;i<n;i++) maxi=Math.max(maxi,dp[i]);
        return maxi;
    }
    boolean check(int ind,int prev,String[] words){
        int indlen=words[ind].length(),prevlen=words[prev].length(),k=0;
        if(indlen==prevlen || indlen>prevlen+1) return false;
        for(int i=0;i<indlen;i++){
            if(k<prevlen && words[ind].charAt(i)==words[prev].charAt(k)) k++;
        }
        if(k==prevlen) return true;
        return false;
    }
    // int helper(int ind,int prev,String[] words,int[][] dp){
    //     if(ind==words.length) return 0;
    //     if(dp[ind][prev+1]!=-1) return dp[ind][prev+1];
    //     int pick=0;
    //     if(prev==-1 || check(ind,prev,words)) pick=helper(ind+1,ind,words,dp)+1;
    //     int not_pick=helper(ind+1,prev,words,dp);
    //     return dp[ind][prev+1]=Math.max(pick,not_pick);
    // }
}