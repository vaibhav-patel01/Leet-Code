
class Solution {
    private int x; 
    public TreeNode removeLeafNodes(TreeNode root, int target) {
        x = target; 
        return solve(root); 
    }
    private TreeNode solve(TreeNode node){
        if(node == null){
            return null; 
        }
        node.left = solve(node.left);
        node.right = solve(node.right); 
        if(node.right == null && node.left == null && node.val == x){
            return null;
        } 
        return node; 
    }
}