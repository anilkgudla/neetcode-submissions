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
    
    Map<Integer, Integer> inordermap = new HashMap<Integer,Integer>();
    int rootIndex = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        inordermap = new HashMap<Integer,Integer>();
        rootIndex = 0;
        for(int i=0;i<inorder.length;i++){
            inordermap.put(inorder[i], i);
        }
        return build(preorder, 0, preorder.length-1);
    }

    TreeNode build(int[] preorder, int left, int right){
        if(left > right){
            return null;
        }
        int root = preorder[rootIndex++];
        TreeNode t = new TreeNode(root);
        int mid = inordermap.get(root);
        t.left = build(preorder, left, mid-1);
        t.right = build(preorder, mid+1, right);
        return t;
    }
}
