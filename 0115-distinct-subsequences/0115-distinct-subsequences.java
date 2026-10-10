class Solution {
    public int numDistinct(String s, String t) {
        int n1=s.length(),n2=t.length(),cnt=0;
        int[] prev=new int[n2+1];
        for(int i=0;i<=n1;i++) prev[0]=1;
        for(int ind1=1;ind1<=n1;ind1++){
            int[] curr=new int[n2+1];
            curr[0]=1;
            for(int ind2=1;ind2<=n2;ind2++){
                int match=0,not_match=0;
                if(s.charAt(ind1-1)==t.charAt(ind2-1)) match=prev[ind2-1]+prev[ind2];
                else not_match=prev[ind2];
                curr[ind2]=match+not_match;
            }
            for(int i=0;i<=n2;i++) prev[i]=curr[i];
        }
        return prev[n2];
    }
}