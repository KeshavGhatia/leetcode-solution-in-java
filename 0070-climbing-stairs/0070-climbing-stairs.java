class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        if(n<=2) return n;
        int prev =1;
        int prevv=2;
        int curr=0;
        for(int i=3;i<=n;i++){
            curr=prev+prevv;
            prev=prevv;
            prevv=curr;
        }
        return curr;
    }
}