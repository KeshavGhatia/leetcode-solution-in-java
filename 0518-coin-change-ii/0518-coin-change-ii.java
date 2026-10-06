class Solution {
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int[] prev=new int[amount+1];
        for(int i=0;i<n;i++) prev[0]=1;
        for(int i=0;i<=amount;i++) prev[i]= i%coins[0]==0 ? 1 : 0;
        for(int ind=1;ind<n;ind++){
            int[] curr=new int[amount+1];
            for(int amt=0;amt<=amount;amt++){
                int pick=0;
                if(amt-coins[ind]>=0) pick=curr[amt-coins[ind]];
                int not_pick=prev[amt];
                curr[amt]=pick+not_pick;
            }
            for(int i=0;i<=amount;i++) prev[i]=curr[i];
        }
        return prev[amount];
    }
}