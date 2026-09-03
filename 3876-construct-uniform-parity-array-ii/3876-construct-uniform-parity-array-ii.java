class Solution {
    public boolean uniformArray(int[] nums1) {
        int n=nums1.length,small=Integer.MAX_VALUE;
        boolean even=true,odd=true;
        for(int i=0;i<n;i++){
            if(nums1[i]<small) small=nums1[i];
            if(nums1[i]%2!=0) even=false;
            if(nums1[i]%2==0) odd=false;
        }
        if(even || odd) return true;
        if(small%2==0) return false;
        return true;
    }
}