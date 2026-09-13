class Solution {
    public int largestOverlap(int[][] img1, int[][] img2) {
        // why used "record Pair" ----->  did'nt use "class" for Pair since i need to access mpp with Pair and it can be done as a normal class with using "record"
        int n=img1.length;
        Map<Pair,Integer> mpp=new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(img1[i][j]==1){
                    for(int k=0;k<n;k++){
                        for(int l=0;l<n;l++){
                            if(img2[k][l]==1) mpp.put(new Pair(k-i,l-j),mpp.getOrDefault(new Pair(k-i,l-j),0)+1);
                        }
                    }
                }
            }
        }
        int max=0;
        for(Pair x : mpp.keySet()){
            max=Math.max(mpp.get(x),max);
        }
        return max;
    }
}
// class Pair{
//     int row;
//     int col;
//     Pair(int i,int j){
//         row=i;
//         col=j;
//     }
// }
record Pair(int row,int col){}