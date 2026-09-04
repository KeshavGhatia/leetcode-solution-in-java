class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int[] min=new int[n];
        int m=Integer.MAX_VALUE;
        for(int i=n-1;i>=0;i--){
            m=Math.min(nums[i],m);
            min[i]=m;
        }
        for(int i=0;i<n;i++){
            m=Math.max(m,nums[i]);
            if((m-min[i])<=k) return i;
        }
        return -1;
    }
}