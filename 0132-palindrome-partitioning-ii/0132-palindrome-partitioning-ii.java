class Solution {
    public int minCut(String s) {
        int n=s.length();
        int[] dp=new int[n];
        boolean[][] is_pal=new boolean[n][n];
        for(int i=0;i<n;i++){ is_pal[i][i]=true; if(i+1<n && s.charAt(i)==s.charAt(i+1)) is_pal[i][i+1]=true; }
        for(int len=3;len<=n;len++){
            for(int left=0;left<=n-len;left++){
                int right=left+len-1;
                if(s.charAt(left)==s.charAt(right) && is_pal[left+1][right-1]) is_pal[left][right]=true;
            }
        }

        Arrays.fill(dp,-1);
        return helper(0,s,dp,is_pal)-1;
    }
    int helper(int ind,String s,int[] dp,boolean[][] is_pal){
        if(ind==s.length()) return 0;
        if(dp[ind]!=-1) return dp[ind];
        // String temp="";
        int res=Integer.MAX_VALUE;
        for(int j=ind;j<s.length();j++){
            // temp+=s.charAt(j);
            if(is_pal[ind][j]) res=Math.min(res,helper(j+1,s,dp,is_pal)+1);
        }
        return dp[ind]=res;
    }
    // boolean is_pali(String temp){
    //     int left=0,right=temp.length()-1;
    //     while(left<=right){ if(temp.charAt(left)==temp.charAt(right)){ left++; right--;} else return false;}
    //     return true;
    // }
}