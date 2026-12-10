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
    public boolean isBalanced(TreeNode root) {
        return helper(root);
    }
    public boolean helper(TreeNode root){
        if(root==null){
            return true;
        }
        int lefth=height(root.left);
        int righth=height(root.right);
        if(Math.abs(lefth-righth)>1){
            return false;
        }
        return helper(root.left) && helper(root.right);
    }
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftH=height(root.left);
        int rightH=height(root.right);
        return 1+Math.max(leftH,rightH);
    }
}