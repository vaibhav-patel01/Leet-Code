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
    int i ;
    List<Integer> nums; 
    List<Integer> dashes; 
    public TreeNode recoverFromPreorder(String order) {
        i =0 ;
        nums = new ArrayList<>();
        dashes = new ArrayList<>();
        dashes.add(0);
        int i= 0; 
        while(i< order.length()) {
            StringBuilder sb= new StringBuilder();
            while(i< order.length() && order.charAt(i) != '-'){
                sb.append(order.charAt(i)) ;
                i++; 
            }
            nums.add(Integer.parseInt(sb.toString()));
            int x= 0; 
            while(i< order.length() && order.charAt(i) == '-'){
                x++; 
                i++; 
            }
            dashes.add(x);
        }
        return solve(-1);
    }
    private TreeNode solve(int pre ){
        if(i >= nums.size()){
            return null; 
        }
        if(dashes.get(i) <= pre){
            return null; 
        }
        TreeNode node = new TreeNode(nums.get(i)); 
        i++;
        node.left = solve(pre+1);
        node.right  =solve(pre+1);
        return node ;
    }
}