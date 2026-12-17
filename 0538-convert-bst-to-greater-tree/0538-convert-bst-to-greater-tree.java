class Solution {
    public TreeNode convertBST(TreeNode root) {
        List<TreeNode> arr = new ArrayList<>();
        inorder(root,arr);
        for(int i=0; i<arr.size(); i++){
            int sum = 0;
            for(int j=i; j<arr.size(); j++){
                sum += arr.get(j).val;
            }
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