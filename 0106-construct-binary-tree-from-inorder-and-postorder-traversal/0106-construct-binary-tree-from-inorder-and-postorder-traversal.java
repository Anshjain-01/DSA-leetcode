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
    int preIndx=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        preIndx=postorder.length-1;
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return helper(postorder,0,inorder.length-1);
    }
    public TreeNode helper(int[] postorder,int start,int end){
        if(start>end)return null;

        int rootVal=postorder[preIndx--];
        TreeNode root=new TreeNode(rootVal);
        int rootIndx=map.get(rootVal);
        root.right=helper(postorder,rootIndx+1,end);
        root.left=helper(postorder,start,rootIndx-1);
        return root;
    }
}