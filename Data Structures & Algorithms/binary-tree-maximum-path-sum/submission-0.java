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
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        postorder(root);
        return maxSum;
    }

    int postorder(TreeNode root){
        if(root == null){
            return 0;
        }
        int left = postorder(root.left);
        int right = postorder(root.right);
        maxSum = Math.max(maxSum, left+right+root.val);
        return Math.max(0, Math.max(left+root.val, right+root.val));
    }

}
