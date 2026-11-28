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
    public void find(TreeNode root,List<Integer> lis){
        if(root==null) return;
        find(root.left,lis);
        lis.add(root.val);
        find(root.right,lis);

    }
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> lis=new ArrayList<>();
        if(root==null) return lis;
        find(root,lis);
        return lis;
        
    }
}