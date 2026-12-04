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
    public int maxDepth(TreeNode root) {
        return deep((root));
    }
    public int deep(TreeNode root){
        if(root==null){
            return 0;

        }
        int lft=deep(root.left);
        int ryt=deep(root.right);
        return Math.max(lft,ryt)+1;
    }
}
