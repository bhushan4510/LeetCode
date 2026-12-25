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
  public boolean isSymmetric(TreeNode root){
    if(root==null) return true;
    
   return is(root.left, root.right);

  }
  public boolean is(TreeNode q , TreeNode p){
   
    if(q==null && p==null) return true;
    if(q==null || p==null) return false;
     if(q.val!=p.val) return false;
    return is(q.left, p.right) && is(q.right,p.left);
  }
    // method 1
//     public boolean isSymmetric(TreeNode root) {
        
//       help(root.left);
//       return isSame(root.left,root.right);
//       // return isSame(  help(root.left),root.right); help method having type void that not allow
//     }
//       public boolean isSame(TreeNode p, TreeNode q) {
//      if(p==null && q==null) return true;
//      if(p==null || q==null) return false;
//      if(p.val!=q.val) return false;
//     return isSame(p.right,q.right) &&isSame(p.left,q.left);
      
//    }
//    public void help(TreeNode root){//preorder
//    if(root==null) return;   
//       TreeNode temp=root.right;
//               root.right=root.left;
//               root.left=temp;
//        help(root.right);
//         help(root.left);
//     }
    
}