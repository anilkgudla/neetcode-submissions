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

public class Codec {

    List<String> values = new ArrayList<>();
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        values.clear();
        preorder(root);
        return String.join(",", values);
    }

    void preorder(TreeNode root){
        if(root == null){
            values.add("N");
            return;
        }
        values.add(String.valueOf(root.val));
        preorder(root.left);
        preorder(root.right);
    }

    int rootIndex;
    String[] stringArr;
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        rootIndex = 0;
        stringArr = data.split(",");
        return prepareTree();
    }

    TreeNode prepareTree(){
        String str = stringArr[rootIndex++];
        if(str.equals("N")){
            return null;
        } 
        TreeNode root = new TreeNode(Integer.valueOf(str));
        root.left = prepareTree();
        root.right = prepareTree();
        return root;
    }
}
