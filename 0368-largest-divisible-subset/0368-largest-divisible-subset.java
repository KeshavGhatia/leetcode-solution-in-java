class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int[] dp=new int[n];
        dp[0]=1;
        int[] hash=new int[n];
        for(int i=1;i<n;i++){
            int maxlen=0,max=-1;
            for(int j=0;j<i;j++){
                if(nums[i]%nums[j]==0 && dp[j]>maxlen){max=j; maxlen=dp[j]; }
            }
            if(max!=-1){
                dp[i]=dp[max]+1;
                hash[i]=max;
            }
            else{
                dp[i]=1;
                hash[i]=i;
            }
        }
        int maxi=0;
        for(int i=0;i<n;i++) maxi=dp[i]>dp[maxi] ? i : maxi;
        List<Integer> ans=new ArrayList<>();
        int ele=maxi;
        while(ele!=hash[ele]){
            ans.add(nums[ele]);
            ele=hash[ele];
        }
        ans.add(nums[ele]);
        Collections.sort(ans);
        return ans;
    }
}