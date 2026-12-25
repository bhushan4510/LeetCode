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
    public TreeNode invertTree(TreeNode root) {
   help(root);
   return root;
   
    }
    
    public void help(TreeNode root){// inorder
   if(root==null) return;
  
     
      TreeNode temp=root.right;
              root.right=root.left;
              root.left=temp;
       help(root.right);
        help(root.left);
    }
      
//     public void help(TreeNode root){// inorder
//    if(root==null) return;
//      help(root.right);
     
//       TreeNode temp=root.right;
//               root.right=root.left;
//               root.left=temp;
//      help(root.right);
//     }
//     public void help(TreeNode root){// preorder
//    if(root==null) return;
//      help(root.right);
//       help(root.left);
//       TreeNode temp=root.right;
//               root.right=root.left;
//               root.left=temp;

//     }
}