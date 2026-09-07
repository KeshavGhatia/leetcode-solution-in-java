class Solution {
    public int distinctSubseqII(String s) {
        int n=s.length();
        if(n==0) return 0;
        int MOD=1_000_000_007;
        int[] mpp=new int[26];
        Arrays.fill(mpp,-1);
        int[] dp=new int[n+1];
        dp[0]=1;
        for(int i=0;i<n;i++){
            int x=s.charAt(i)-'a';
            dp[i+1]=(2*dp[i])%MOD;
            if(mpp[x]>=0){
                dp[i+1]=(dp[i+1]-dp[mpp[x]]+MOD)%MOD;
            }
            mpp[x]=i;
        }
        dp[n]--;
        if(dp[n]<0) dp[n]+=MOD;
        return dp[n];
    }
}