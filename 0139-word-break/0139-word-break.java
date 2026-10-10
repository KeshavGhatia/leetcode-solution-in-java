class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> st=new HashSet<>(wordDict);
        int n=s.length();
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(0,s,st,dp);
    }
    boolean helper(int start,String s,Set<String> st,int[] dp){
        if(start==s.length()) return true;
        if(dp[start]!=-1) return dp[start]==0 ? false : true;
        for(int end=start+1;end<=s.length();end++){
            if(st.contains(s.substring(start,end))){
                if(helper(end,s,st,dp)){dp[start]=1; return true; }
            }
        }
        dp[start]=0;
        return false;
    }
}