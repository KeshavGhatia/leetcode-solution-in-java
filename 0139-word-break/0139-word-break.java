class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> st=new HashSet<>(wordDict);
        int n=s.length();
        boolean[] dp=new boolean[n+1];
        dp[n]=true;
        for(int start=n-1;start>=0;start--){
            for(int end=start+1;end<=n;end++){
                if(st.contains(s.substring(start,end)) && dp[end]) {dp[start]=true; break;}
            }
        }
        return dp[0];
    }
}