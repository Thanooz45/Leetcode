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
    public void find(TreeNode root,List<Integer> lis, int lvl){
        if(root==null) return;
        if(lis.size()==lvl){
            lis.add(root.val);
        }
        if(root.right!=null) find(root.right,lis,lvl+1);
        if(root.left!=null) find(root.left,lis,lvl+1);
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> lis=new ArrayList<>();
        if(root==null) return lis;

        find(root,lis,0);
        return lis;
    }
}