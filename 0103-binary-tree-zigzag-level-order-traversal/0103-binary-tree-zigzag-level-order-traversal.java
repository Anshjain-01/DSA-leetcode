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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean zz=false;
        while (!q.isEmpty()) {
            int size = q.size();
            int[] temparr=new int[size];
            int z=0;
            zz=(zz)?false:true;
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
               if(zz){
                list.add(curr.val);
               }  else {
                temparr[z]=curr.val;
                z++;
               }
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                } 
            }
            if(!zz){
            for(int i=size-1;i>=0;i--){
                list.add(temparr[i]);
            }
            }
            ans.add(list);
        }
        return ans;
    }
}