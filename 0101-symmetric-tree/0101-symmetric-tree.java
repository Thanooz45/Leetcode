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
    public boolean find(TreeNode lf,TreeNode ri){
        if(lf==null || ri==null) return lf==ri;
        boolean valeq=lf.val==ri.val;
        boolean left=find(lf.left,ri.right);
        boolean right=find(lf.right,ri.left);
        return valeq && left&& right;
    }
    public boolean isSymmetric(TreeNode root) {

        if(root==null) return false;
        return find(root.left,root.right);
        
    }
}