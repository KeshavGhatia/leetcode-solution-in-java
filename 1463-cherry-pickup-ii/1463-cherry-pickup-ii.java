class Solution {
    public int cherryPickup(int[][] grid) {
        int n=grid.length,m=grid[0].length;
        int[][] front=new int[m][m];
        for(int j1=0;j1<m;j1++){
            for(int j2=0;j2<m;j2++){
                if(j1==j2) front[j1][j2]=grid[n-1][j1];
                else front[j1][j2]=grid[n-1][j1]+grid[n-1][j2];
            }
        }
        for(int i=n-2;i>=0;i--){
            int[][] curr=new int[m][m];
            for(int j1=0;j1<m;j1++){
                for(int j2=0;j2<m;j2++){
                    int max=0;
                    for(int x=-1;x<=1;x++){
                        for(int y=-1;y<=1;y++){
                            if(j1+x<0 || j1+x>=m || j2+y<0 || j2+y>=m) continue;
                            if(j1==j2) max=Math.max(max,grid[i][j1]+front[j1+x][j2+y]);
                            else max=Math.max(max,grid[i][j1]+grid[i][j2]+front[j1+x][j2+y]);
                        }
                    }
                    curr[j1][j2]=max;
                }
            }
            for(int x=0;x<m;x++) front[x]=curr[x];
        }
        return front[0][m-1];
    }
}