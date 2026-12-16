class Solution {
    public boolean isValidBST(TreeNode root) {
        List<Integer> arr = new ArrayList<>();
        dfs(root,arr);
        for(int i=0; i<arr.size()-1; i++){
            if(arr.get(i)>=arr.get(i+1)) return false;
        }
        return true;
    }
    public void dfs(TreeNode root , List<Integer> arr){
        if(root==null) return;
        dfs(root.left,arr);
        arr.add(root.val);
        dfs(root.right,arr);
    }
}