class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length,sum=0;
        for(int i=0;i<n;i++) sum+=stones[i];
        int[][] dp=new int[n][sum/2+1];
        for(int[] i : dp) Arrays.fill(i,-1);
        helper(n-1,sum/2,stones,dp);
        for(int i=sum/2;i>=0;i--) if(helper(n-1,i,stones,dp)) return sum-2*i;
        return 0;
    }
    boolean helper(int ind,int target,int[] stones,int[][] dp){
        if(target==0) return true;
        if(target<0) return false;
        if(ind==0) return target==stones[0];
        if(dp[ind][target]!=-1) return dp[ind][target]== 1 ? true : false; 
        boolean pick=helper(ind-1,target-stones[ind],stones,dp);
        boolean not_pick=helper(ind-1,target,stones,dp);
        dp[ind][target]= (pick || not_pick) ? 1 : 0;
        return (pick || not_pick);
    }
}