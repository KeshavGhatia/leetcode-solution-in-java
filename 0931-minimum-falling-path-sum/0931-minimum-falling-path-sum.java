class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length,min=Integer.MAX_VALUE;
        int[] prev=new int[n];
        int[] curr=new int[n];
        for(int i=0;i<n;i++) prev[i]=matrix[0][i];
        for(int i=1;i<n;i++){
            int left_up=Integer.MAX_VALUE;
            int up=Integer.MAX_VALUE;
            int right_up=Integer.MAX_VALUE;

            for(int j=0;j<n;j++){
                if(i-1>=0){
                    if(j-1>=0) left_up=prev[j-1];
                    up=prev[j];
                    if(j+1<n) right_up=prev[j+1];

                }
                curr[j]=Math.min(left_up,Math.min(up,right_up))+matrix[i][j];
            }
            for(int k=0;k<n;k++) prev[k]=curr[k];
        }
        for(int i=0;i<n;i++) min=Math.min(min,prev[i]);
        return min;
    }
}