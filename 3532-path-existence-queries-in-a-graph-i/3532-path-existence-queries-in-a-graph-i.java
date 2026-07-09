class Solution {
    List<Integer> parent=new ArrayList<>();
    List<Integer> size=new ArrayList<>();
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        for(int i=0;i<n;i++){
            parent.add(i);
            size.add(1);
        }
        for(int i=0;i<(n-1);i++){
            int j=i+1;
            if(Math.abs(nums[i]-nums[j])<=maxDiff){
                    UnionSize(i,j);
            }
        }
        int m=queries.length;
        boolean[] ans=new boolean[m];
        for(int i=0;i<m;i++){
            int u=queries[i][0];
            int v=queries[i][1];
            if(findUP(u)==findUP(v)) ans[i]=true;
            else ans[i]=false;
        }
        return ans;
    }
    int findUP(int node){
        if(node==parent.get(node)) return node;
        int ulp=findUP(parent.get(node));
        parent.set(node,ulp);
        return ulp;
    }
    void UnionSize(int u,int v){
        int ulp_u=findUP(u);
        int ulp_v=findUP(v);
        if(ulp_u==ulp_v) return;
        if(size.get(ulp_u)>size.get(ulp_v)){
            parent.set(ulp_v,ulp_u);
            size.set(ulp_u,size.get(ulp_u)+size.get(ulp_v));
        }
        else{
            parent.set(ulp_u,ulp_v);
            size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
        }
    }
}