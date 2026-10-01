class Solution {
    public int maxProfit(int k, int[] prices) {
        int n=prices.length;
        int[] next=new int[2*k+1];
        for(int ind=n-1;ind>=0;ind--){
            int[] curr=new int[2*k+1];
            for(int trans=0;trans<2*k;trans++){
                if(trans%2==0) curr[trans]=Math.max(next[trans+1]-prices[ind],next[trans]);
                else curr[trans]=Math.max(next[trans+1]+prices[ind],next[trans]);
            }
            for(int i=0;i<2*k;i++) next[i]=curr[i];
        }
        return next[0];
    }
}