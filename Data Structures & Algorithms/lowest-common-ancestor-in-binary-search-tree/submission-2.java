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
    public void list(TreeNode root , List<TreeNode> list ,TreeNode p){
        if(root == null){
            return ;
        }
        if(root == p){
            list.add(root);
            return;
        }
        list.add(root);
        if(root.val > p.val){
            list(root.left , list,p);
        }
        else{
            list(root.right,list,p);
        }
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        LinkedList<TreeNode> listp = new LinkedList<>();
        List<TreeNode> listq = new LinkedList<>();
        TreeNode ans =null;
        list(root,listp,p);
        list(root,listq,q);
        int i = 0;
        while (i < listp.size() && i < listq.size()) {
            if(listp.get(i) != listq.get(i)){
                break;
            }
            ans=listp.get(i);
            i++;
        }
        return ans;


    }
}
