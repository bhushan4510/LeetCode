class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root, arr, ans);
        return ans;
    }

    void dfs(TreeNode root, ArrayList<Integer> arr, List<String> ans){
        if(root == null) return;
        arr.add(root.val);

        if(root.left == null && root.right == null){      // leaf: build the string
            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < arr.size(); i++){
                if(i > 0) sb.append("->");
                sb.append(arr.get(i));
            }
            ans.add(sb.toString());
        }

        dfs(root.left, arr, ans);
        dfs(root.right, arr, ans);
        arr.remove(arr.size()-1);                          // backtracking
    }
}