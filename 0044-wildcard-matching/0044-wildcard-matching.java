class Solution {
    public boolean isMatch(String s, String p) {
        int n1=s.length(),n2=p.length();
        boolean[] prev=new boolean[n2+1];
        prev[0]=true;
        for(int i=1;i<=n2;i++){if(p.charAt(i-1)=='*') prev[i]=true; else break;}
        for(int ind1=1;ind1<=n1;ind1++){
            boolean[] curr=new boolean[n2+1];
            for(int ind2=1;ind2<=n2;ind2++){
                boolean match=false,not_match=false;
                if(s.charAt(ind1-1)==p.charAt(ind2-1) || p.charAt(ind2-1)=='?') match=prev[ind2-1];
                else if(p.charAt(ind2-1)=='*'){
                not_match=prev[ind2-1] || curr[ind2-1] || prev[ind2];
                }
                curr[ind2]=match || not_match;
            }
            for(int i=0;i<=n2;i++) prev[i]=curr[i];
        }
        return prev[n2];
    }
}