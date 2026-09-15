class Solution {
    public int maxPalindromes(String s, int k) {
        int n=s.length(),start=0,cnt=0;
        while(start<n){
            if(start<n && start+k-1<n && check(start,start+k-1,s)){
                cnt++;
                start+=k-1;
            }
            else if(start<n && start+k<n && check(start,start+k,s)){
                cnt++;
                start+=k;
            }
            start++;
        }
        return cnt;
    }
    boolean check(int start,int end,String s){
        int left=start,right=end;
        while(left<=right){
            if(s.charAt(left)!=s.charAt(right)) return false;
                left++;
                right--;
        }
        return true;
    }
}