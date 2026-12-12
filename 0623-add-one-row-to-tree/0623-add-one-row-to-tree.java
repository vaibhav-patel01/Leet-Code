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
    int x ; 
    int depth; 
    public TreeNode addOneRow(TreeNode root, int val, int d) {
        x = val;
        depth = d;  
        return solve(root, 1, false); 
    }
    private TreeNode solve(TreeNode node , int d, boolean right){
        if(node == null && d != depth){
            return null; 
        }
        if(d== depth){
            TreeNode newNode= new TreeNode(x);
            if(right){
                newNode.right = node; 
            }else{
                newNode.left= node; 
            }
            return newNode; 
        }
        node.right = solve(node.right, d+1, true);
        node.left = solve(node.left, d+1, false) ;
        return node ; 
    }
}