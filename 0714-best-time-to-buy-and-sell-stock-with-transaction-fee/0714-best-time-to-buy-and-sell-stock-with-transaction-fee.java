class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        int[] next=new int[2];
        for(int ind=n-1;ind>=0;ind--){
            int[] curr=new int[2];
            for(int buy=0;buy<2;buy++){
                if(buy==1) curr[buy]=Math.max(next[0]-prices[ind]-fee,next[1]);
                else curr[buy]=Math.max(next[1]+prices[ind],next[0]);
            }
            for(int i=0;i<2;i++) next[i]=curr[i];
        }
        return next[1];
    }
}