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
    int count = 0;
    public int pathSum(TreeNode root, int targetSum) {
        count = 0;
        preorder(root, targetSum);
        return count;
    }
    public void preorder(TreeNode root, int targetSum) {
        if(root == null)    return;

        hasPathSum(root, targetSum);
        preorder(root.left, targetSum);
        preorder(root.right, targetSum);
        
    }
    public void hasPathSum(TreeNode root, long targetSum) {
        if(root == null)    return;
        if(targetSum == root.val)    {
            count++;
        }
        hasPathSum(root.left, targetSum - root.val);
        hasPathSum(root.right, targetSum - root.val);
    }
}