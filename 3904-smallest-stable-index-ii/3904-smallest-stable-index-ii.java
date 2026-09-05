class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int[] min=new int[n];
        int suffix_min=Integer.MAX_VALUE;
        for(int i=n-1;i>=0;i--){
            suffix_min=Math.min(nums[i],suffix_min);
            min[i]=suffix_min;
        }
        int prefix_max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            prefix_max=Math.max(prefix_max,nums[i]);
            if((prefix_max-min[i])<=k) return i;
        }
        return -1;
    }
}