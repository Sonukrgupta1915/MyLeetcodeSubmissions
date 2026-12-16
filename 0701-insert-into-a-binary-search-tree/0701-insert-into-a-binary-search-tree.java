class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        dfs(root,val);
        return root;
    }
    public TreeNode dfs(TreeNode root, int val){
        if(root.val > val){
            if(root.left == null){
                TreeNode temp = new TreeNode(val);
                root.left = temp;
                return root;
            }
            return dfs(root.left, val);
        }
        else if(root.val < val){
            if(root.right == null){
                TreeNode temp = new TreeNode(val);
                root.right = temp;
                return root;
            }
            return dfs(root.right, val);
        }
        return root;
    }
    
}