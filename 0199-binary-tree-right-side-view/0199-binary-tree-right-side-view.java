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
    public List<Integer> rightSideView(TreeNode root) {
        
        List<Integer> ans=new ArrayList<>();
        viwe(root,0,ans);
        return ans;
    }
    public void viwe(TreeNode root, int level, List<Integer> ans){
      if(root==null) return ;

      if(level>=ans.size()) ans.add(root.val);
      else ans.set(level,root.val);
      viwe(root.left,level+1,ans);
      viwe(root.right,level+1,ans);

    }
}