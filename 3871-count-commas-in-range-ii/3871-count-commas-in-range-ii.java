class Solution {
    public long countCommas(long n) {
        long cnt=0,x=n,flow=1,fl=1000,res=0;
        while(x!=0){
            x=x/1000;
            if((fl-1)<n){
                res+=(fl-flow)*cnt;
            }
            else res+=(n-flow+1)*cnt;
            flow*=1000;
            fl*=1000;
            cnt++;
        }
        return res;
    }
}