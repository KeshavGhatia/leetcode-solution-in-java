class Solution {
    public int minMoves(String[] classroom, int energy) {
        Queue<Pair> q=new LinkedList<>();
        int n=classroom.length,m=classroom[0].length(),row=-1,col=-1,cnt=0;
        int[][] litterID=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(classroom[i].charAt(j)=='S'){
                    row=i;
                    col=j;
                }

                if(classroom[i].charAt(j)=='L'){
                    litterID[i][j]=cnt;
                    cnt++;
                }
                else litterID[i][j]=-1;
            }
        }
        if(cnt==0) return 0;
        int bestEnergy[][][]=new int[n][m][1<<cnt];
        for(int[][] a : bestEnergy) for(int[] b : a) Arrays.fill(b,-1);
        if(row==-1 || col==-1) return -1;
        q.offer(new Pair(row,col,0,energy,0));
        int[] drow={1,-1,0,0};
        int[] dcol={0,0,-1,1};
        while(!q.isEmpty()){
            Pair x=q.poll();
            int r=x.row;
            int c=x.col;
            int currm=x.mask;
            if(x.e<=bestEnergy[r][c][currm]) continue;
            if(currm==(1<<cnt)-1) return x.steps;
            bestEnergy[r][c][currm]=x.e;
            for(int i=0;i<4;i++){
                int dr=drow[i]+r;
                int dc=dcol[i]+c;
                if(dr>=0 && dc>=0 && dr<n && dc<m){
                    if(x.e>0){
                        if(classroom[dr].charAt(dc)=='R') q.offer(new Pair(dr,dc,currm,energy,x.steps+1));
                        else if(classroom[dr].charAt(dc)=='L') q.offer(new Pair(dr,dc,currm | (1<<litterID[dr][dc]),x.e-1,x.steps+1));
                        else if(classroom[dr].charAt(dc)=='.' || classroom[dr].charAt(dc)=='S') q.offer(new Pair(dr,dc,currm,x.e-1,x.steps+1));
                    }
                }
            }
        }
        return -1;
    }
}
class Pair{
    int row;
    int col;
    int mask;
    int e;
    int steps;
    Pair(int r,int c,int m,int ener,int s){
        row=r;
        col=c;
        mask=m;
        e=ener;
        steps=s;
    }
}