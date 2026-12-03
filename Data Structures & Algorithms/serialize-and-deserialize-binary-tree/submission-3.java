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

    List<String> result;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        result = new ArrayList<>();
        preorder(root);
        return String.join(",", result);
    }

    void preorder(TreeNode root){
        if(root == null){
            result.add("N");
            return;
        }
        result.add(String.valueOf(root.val));
        preorder(root.left);
        preorder(root.right);
    }

    String[] dataarr;
    int index;
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        dataarr = data.split(",");
        index = 0;
        return prepareTree();
    }

    TreeNode prepareTree(){
        String s = dataarr[index++];
        if(s.equals("N")){
            return null;
        }
        TreeNode t = new TreeNode(Integer.valueOf(s));
        t.left = prepareTree();
        t.right = prepareTree();
        return t;
    }
}
