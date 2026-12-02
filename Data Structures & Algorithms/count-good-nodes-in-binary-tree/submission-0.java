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
    public int goodNodes(TreeNode root) {
        int maxsofar = Integer.MIN_VALUE;
        return solve(root,maxsofar);

    }
    public int solve(TreeNode root , int maxsofar){
        int current =0;
        if(root == null){
            return 0;
        }
        if(root.val>=maxsofar){
            current =1;
        }
        maxsofar = Math.max(root.val , maxsofar);
        int left = solve(root.left , maxsofar);
        int right = solve(root.right,maxsofar);
        return current + left + right;
    }
}
