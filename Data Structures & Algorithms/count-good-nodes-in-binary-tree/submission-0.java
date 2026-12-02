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
        if(root == null){
            return 0;
        }
        int left = count(root.left, root.val);
        int right = count(root.right, root.val);
        return left + right + 1;
    }
    int count(TreeNode root, int value){
        if(root == null){
            return 0;
        }
        int count = 0;
        if(root.val >= value){
            count++;
            value = root.val;
        }
        int left = count(root.left, value);
        int right = count(root.right, value);
        return left + right + count;
    }
}
