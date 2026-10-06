class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        if(n==1) return 1;
        int[] previous=new int[n+1];
        previous[n]=1;
        for(int i=0;i<n;i++) previous[i]= nums[0]<nums[i] ? 1 : 0;
        for(int ind=1;ind<n;ind++){
            int[] curr=new int[n+1];
            for(int prev=0;prev<=n;prev++){
                int pick=0;
                if(prev==nums.length || nums[prev]>nums[ind]) pick=previous[ind]+1;
                int not_pick=previous[prev];
                curr[prev]=Math.max(pick,not_pick);
            }
            for(int i=0;i<=n;i++) previous[i]=curr[i];
        }
        return previous[n];
    }
}