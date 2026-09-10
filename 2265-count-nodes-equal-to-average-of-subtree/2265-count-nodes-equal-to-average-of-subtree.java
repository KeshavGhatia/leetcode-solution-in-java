/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int res=0;
    public int averageOfSubtree(TreeNode root) {
        helper(root);
        return res;
    }
    Pair helper(TreeNode node){
        if(node==null) return new Pair(0,0);
        Pair left=helper(node.left);
        Pair right=helper(node.right);
        if((left.sum+right.sum+node.val)/(left.cnt+right.cnt+1)==node.val) res++;
        return new Pair(left.sum+right.sum+node.val,left.cnt+right.cnt+1);
    }
}
class Pair{
    int sum;
    int cnt;
    Pair(int s, int c){
        sum=s;
        cnt=c;
    }
}