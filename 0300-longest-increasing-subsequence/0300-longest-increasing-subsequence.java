class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length,k=0;
        if(n==1) return 1;
        int[] tail=new int[n+1];
        Arrays.fill(tail,Integer.MIN_VALUE);
        for(int i=0;i<n;i++){
            if(nums[i]>tail[k]){
                k++;
                tail[k]=nums[i];
            }
            else{
                int left=0,right=k;
                while(left<=right){
                    int mid=left+(right-left)/2;
                    if(tail[mid]>=nums[i]) right=mid-1;
                    else left=mid+1;
                }
                tail[left]=nums[i];
            }
        }
        return k;
    }
}