class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[] next=new int[2];
        next[0]=0;
        next[1]=0;
        for(int ind=n-1;ind>=0;ind--){
            int[] curr=new int[2];
            for(int buy=0;buy<=1;buy++){
                if(buy==1) curr[buy]=Math.max(next[0]-prices[ind],next[1]);
                else curr[buy]=Math.max(next[1]+prices[ind],next[0]);
            }
            next[0]=curr[0];
            next[1]=curr[1];
        }
        return next[1];
    }
}