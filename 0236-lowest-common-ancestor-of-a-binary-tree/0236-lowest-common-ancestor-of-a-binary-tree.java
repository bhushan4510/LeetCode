/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
 if(root==null) return null;

 if(root==p ||root==q) return root;

 TreeNode l=lowestCommonAncestor(root.left,p,q);
 TreeNode r=lowestCommonAncestor(root.right,p,q);

 if(l!=null && r!=null) return root;
 if(l==null) return r;
 else return l;

}


    // public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    //     if(root==null) return null;
    //     if(root==p || root==q) return root;
    //    boolean pleft= exist(root.left,p);
    //    boolean qright=exist(root.right,q);
    //    if(pleft && !qright) return lowestCommonAncestor(root.left,p,q);
    //    if(!pleft && qright) return lowestCommonAncestor(root.right,p,q);
    //    else{
    //      return root;
    //    }


    // }
    // public boolean exist(TreeNode root, TreeNode val){
    //     if(root==null) return false;
    //     if(root==val) return true;
    //    return exist(root.left,val) || exist(root.right,val);
    // }
}