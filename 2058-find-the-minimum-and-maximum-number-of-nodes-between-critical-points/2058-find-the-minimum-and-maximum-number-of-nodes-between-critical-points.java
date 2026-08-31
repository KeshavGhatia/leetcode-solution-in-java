/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode temp=head,prev=null;
        boolean critical=false;
        int cnt=0,firstpos=-1,prevpos=-1,min=Integer.MAX_VALUE,max=-1;
        while(temp!=null){
            if(prev!=null && temp.next!=null){
                if((temp.val>prev.val && temp.val>temp.next.val) || (temp.val<prev.val && temp.val<temp.next.val)) critical=true;
            }
            if(critical){
                if(firstpos==-1){
                    firstpos=cnt;
                    prevpos=cnt;
                }
                else{
                    min=Math.min(cnt-prevpos,min);
                    max=cnt-firstpos;
                    prevpos=cnt;
                }
            }
            prev=temp;
            temp=temp.next;
            cnt++;
            critical=false;
        }
        min=(min==Integer.MAX_VALUE)? -1 : min;
        return new int[] {min,max};
    }
}