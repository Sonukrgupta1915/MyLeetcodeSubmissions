class Solution {
    public TreeNode convertBST(TreeNode root) {
        List<TreeNode> arr = new ArrayList<>();
        inorder(root,arr);
        int sum = 0;
        for(int i=arr.size()-1; i>=0; i--){
            sum += arr.get(i).val;
            arr.get(i).val = sum;
        }
        return root;
    }
    public void inorder(TreeNode root, List<TreeNode> arr){
        if(root==null) return;
        inorder(root.left, arr);
        arr.add(root);
        inorder(root.right, arr);
    }
}