class Solution {
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> arr = new ArrayList<>();
        if(root==null) return 0;
        dfs(root,arr);
        int ans = 0;
        for(int i=0; i<=arr.size()-1;i++){
            if(i==k-1){
                ans = arr.get(i);
            }
        }
        return ans;
    }
    public void dfs(TreeNode root, List<Integer> arr){
        if(root==null) return;
        dfs(root.left,arr);
        arr.add(root.val);
        dfs(root.right,arr);
    }
}