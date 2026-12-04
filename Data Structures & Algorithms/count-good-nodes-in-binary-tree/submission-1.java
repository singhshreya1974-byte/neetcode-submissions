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
    int g=0;
    public int goodNodes(TreeNode root) {
        good(root,Integer.MIN_VALUE);
        return g;

    }
    public void good(TreeNode root,int max){
        if(root==null) return;

        if(root.val>=max){
            g++;
            max=root.val;
        }
        good(root.left,max);
        good(root.right,max);
    }
}
