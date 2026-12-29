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
    List<List<Integer>> list = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        list.clear();
        hasPathSum(root, targetSum, new ArrayList());

        return list;

    }
    public boolean hasPathSum(TreeNode root, int targetSum, List<Integer> path) {
        if(root == null)    return false;
        if(root.left == null && root.right == null && targetSum == root.val) {
            path.add(root.val);
            list.add(new ArrayList(path));
            path.remove(path.size()-1);
            return true;
        }        

        path.add(root.val);
        boolean l = hasPathSum(root.left, targetSum - root.val, path);
        boolean r = hasPathSum(root.right, targetSum - root.val, path);
        path.remove(path.size()-1);
            
        return l || r;
    }
}