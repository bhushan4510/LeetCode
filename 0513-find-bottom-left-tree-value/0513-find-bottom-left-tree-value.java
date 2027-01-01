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
     Integer left(TreeNode root, int l, int c){
        if(root == null) return null;
        if(l == c) return root.val;                 // first node found on the last level
        Integer x = left(root.left, l, c+1);        // try left first
        if(x != null) return x;                     // found on the left, pass it up
        return left(root.right, l, c+1);            // otherwise try right
    }
    public int findBottomLeftValue(TreeNode root) {
        int l=level(root);
        return left(root,l,1);
                
    }
    public int level(TreeNode root){

        if(root==null) return 0;
         return 1+Math.max(level(root.left),level(root.right));
    }
}