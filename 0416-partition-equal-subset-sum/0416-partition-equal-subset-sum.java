class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++) sum+=nums[i];
        if(sum%2!=0) return false;
        int req=sum/2+1;
        boolean[] prev=new boolean[req];
        prev[0]=true;
        for(int ind=1;ind<n;ind++){
            boolean[] curr=new boolean[req];
            curr[0]=true;
            for(int target=1;target<req;target++){
                boolean not_pick=prev[target];
                boolean pick=false;
                if(target>=nums[ind]) pick=prev[target-nums[ind]];
                curr[target]= pick || not_pick;
            }
            for(int i=0;i<req;i++) prev[i]=curr[i];
        }
        return prev[req-1];
    }
}