class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length,sum=0;
        for(int i=0;i<n;i++) sum+=nums[i];
        if(target+sum<0 || (target+sum)%2!=0 || target>sum) return 0;
        int[] prev=new int[sum+1];
        if((target+sum)/2<=sum && (target+sum)/2>=0) prev[(target+sum)/2]++;
        if(((target+sum)/2-nums[0])>=0) prev[(target+sum)/2-nums[0]]++;
        for(int ind=1;ind<n;ind++){
            int[] curr=new int[sum+1];
            for(int Sp=0;Sp<=sum;Sp++){
                int pick_pos=0;
                if(Sp+nums[ind]<=sum) pick_pos=prev[Sp+nums[ind]];
                int not_pick_pos=prev[Sp];
                curr[Sp]=pick_pos+not_pick_pos;
            }
            for(int i=0;i<=sum;i++) prev[i]=curr[i];
        }
        return prev[0];
    }
}