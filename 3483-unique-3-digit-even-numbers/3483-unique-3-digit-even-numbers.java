class Solution {
    public int totalNumbers(int[] digits) {
        int n=digits.length;
        boolean[] check= new boolean[1000];
        int cnt=0,x=0,y=0,z=0;
        for(int i=0;i<n;i++){
            x=digits[i];
            for(int j=0;j<n;j++){
                if(j==i) continue;
                y=digits[j]*10;
                for(int k=0;k<n;k++){
                    if(k==i || k==j || digits[k]==0) continue; 
                    z=digits[k]*100;
                    int xyz=z+y+x;
                    if(xyz%2==0 && !check[xyz]){
                        cnt++;
                        check[xyz]=true;
                    }
                }
            }
        }
        return cnt;
    }
}