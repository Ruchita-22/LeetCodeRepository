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
    int maxH = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        maxH = 0;
        height(root);
        return maxH;
    }

    private int height(TreeNode root) {
        if(root == null)    return 0-1;

        int left = height(root.left);
        int right = height(root.right);
        
        maxH = Math.max(maxH, 2+left+right);

        return 1 + Math.max(left,right);
    }
}