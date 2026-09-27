class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        // int[][] next=new int[2][3];
        int[] next_buy=new int[3];
        // int next_buy_1;
        int[] next_notbuy=new int[3];
        // int next_notbuy_1;
        int[] curr_buy=new int[3];
        // int curr_buy_1;
        int[] curr_notbuy=new int[3];
        // int curr_notbuy_1;

        for(int ind=n-1;ind>=0;ind--){
            for(int count=0;count<=1;count++){
                curr_buy[count]=Math.max(next_notbuy[count]-prices[ind],next_buy[count]);
                curr_notbuy[count]=Math.max(next_buy[count+1]+prices[ind],next_notbuy[count]);
            }
            for(int y=0;y<3;y++){
                next_buy[y]=curr_buy[y];
                next_notbuy[y]=curr_notbuy[y];
            }
        }
        return next_buy[0];
    }
}