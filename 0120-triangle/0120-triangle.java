class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size(),min=Integer.MAX_VALUE;
        List<List<Integer>> dp=new ArrayList<>();
        for(int i=0;i<n;i++){
            int m=triangle.get(i).size();
            dp.add(new ArrayList<>(triangle.get(i)));
            for(int j=0;j<m;j++){
                dp.get(i).set(j,triangle.get(i).get(j));
            }
        }
        for(List<Integer> list : dp) Collections.fill(list,Integer.MAX_VALUE);
        for(int i=0;i<triangle.get(n-1).size();i++) min=Math.min(min,helper(n-1,i,triangle,dp));
        return min;
    }
    int helper(int row,int col,List<List<Integer>> triangle,List<List<Integer>> dp){
        if(row<0 || col<0 || col>=triangle.get(row).size()) return Integer.MAX_VALUE;
        if(row==0) return triangle.get(row).get(col);
        if(dp.get(row).get(col)!=Integer.MAX_VALUE) return dp.get(row).get(col);
        int up=helper(row-1,col-1,triangle,dp);
        int up_right=helper(row-1,col,triangle,dp);
        dp.get(row).set(col,Math.min(up,up_right)+triangle.get(row).get(col));
        return dp.get(row).get(col);
    }
}