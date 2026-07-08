class Solution {
    public int[] sumAndMultiply(String s, int[][] queries) {
        int MOD=1_000_000_007;
        int n=s.length();
        int[] pre=new int[n+1];
        long[] concate=new long[n+1];
        long[] pow10=new long[n+1];

        pow10[0]=1;
        for(int i=1;i<n;i++){
            pow10[i]=(pow10[i-1]*10)%MOD;
        }
        int[] pos=new int[n+1];
        for(int i=0;i<n;i++){
            int cur=s.charAt(i)-'0';
            pre[i+1]=pre[i]+cur;
            concate[i+1]=cur>0 ? (concate[i]*10+cur)%MOD : concate[i];
            pos[i+1]=pos[i]+(cur>0 ? 1 : 0);
        }
        int[] ans=new int[queries.length];
        
        for(int i=0;i<queries.length;i++){
            int start=queries[i][0];
            int end=queries[i][1]+1;
            int len=pos[end]-pos[start];
            long ansval=(concate[end]-((concate[start]*pow10[len])%MOD)+MOD)%MOD;
            long cursum=pre[end]-pre[start];
            ans[i]=(int)((ansval*cursum)%MOD);
        }
        return ans;
    }
}