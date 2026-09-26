class Solution {
    public int countSquares(int[][] matrix) {
        int n=matrix.length,m=matrix[0].length,ans=0;
        int[] prev=new int[m];
        for(int i=0;i<m;i++){
            prev[i]=matrix[0][i];
            ans+=matrix[0][i];
        }
        for(int i=1;i<n;i++){
            int[] curr=new int[m];
            curr[0]=matrix[i][0];
            for(int j=1;j<m;j++){
                if(matrix[i][j]==1) curr[j]=Math.min(curr[j-1],Math.min(prev[j-1],prev[j]))+1;
            }
            for(int x=0;x<m;x++){
                prev[x]=curr[x];
                ans+=curr[x];
            } 
        }
        return ans;
    }
}