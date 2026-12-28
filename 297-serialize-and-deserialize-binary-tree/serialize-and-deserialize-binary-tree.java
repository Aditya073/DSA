/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    StringBuilder ans = new StringBuilder();

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder ans = new StringBuilder();
        serializeHelper(root, ans);
        return ans.toString();
    }

    public void serializeHelper(TreeNode root, StringBuilder ans) {
        if (root == null) {
            ans.append("n,");
            return;
        }

        ans.append(root.val).append(",");
        serializeHelper(root.left, ans);
        serializeHelper(root.right, ans);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] strArr = data.split(",");
        List<String> strr = new LinkedList<String>(Arrays.asList(strArr));

        return deserializeHelper(strr);
    }

    public TreeNode deserializeHelper(List<String> str) {

        String curr = str.remove(0);

        if (curr.equals("n")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(curr));

        root.left = deserializeHelper(str);
        root.right = deserializeHelper(str);

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));