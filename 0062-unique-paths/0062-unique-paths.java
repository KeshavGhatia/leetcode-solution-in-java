class Solution {
    public int uniquePaths(int m, int n) {
        int[] prev=new int[n];
        int[] curr=new int[n];
        curr[0]=1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i-1>=0) curr[j]+=prev[j];
                if(j-1>=0) curr[j]+=curr[j-1];
            }
            for(int k=0;k<n;k++){
                prev[k]=curr[k];
                curr[k]=0;
            }
        }
        return prev[n-1];
        
    }
}