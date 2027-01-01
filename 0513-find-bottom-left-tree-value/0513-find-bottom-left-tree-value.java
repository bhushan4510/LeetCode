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
     public int findBottomLeftValue(TreeNode root){
        Queue<TreeNode> q=new LinkedList<>();
       TreeNode curr=root;
        q.add(root);
        while(q.size()>0){
            curr=q.remove();
              if(curr.right!=null) q.add(curr.right);

            if(curr.left!=null) q.add(curr.left);
          
        }
     return curr.val;

        
     }
    //  Integer left(TreeNode root, int l, int c){
    //     if(root == null) return null;
    //     if(l == c) return root.val;    
    //     Integer x = left(root.left, l, c+1);        // try left first
    //     if(x != null) return x;                     // found on the left, pass it up
    //     return left(root.right, l, c+1);            // otherwise try right
    // }
    // public int findBottomLeftValue(TreeNode root) {
    //     int l=level(root);
    //     return left(root,l,1);
                
    // }
    // public int level(TreeNode root){

    //     if(root==null) return 0;
    //      return 1+Math.max(level(root.left),level(root.right));
    // }
}