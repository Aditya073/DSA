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
    int currMin = 0;
    int currMax = 0;

    public int maxAncestorDiff(TreeNode root) {
        int ans = 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode temp = queue.poll();

            if (temp.left != null) {
                queue.add(temp.left);
            }
            if (temp.right != null) {
                queue.add(temp.right);
            }

            currMin = Integer.MAX_VALUE;
            currMax = Integer.MIN_VALUE;

            minValue(temp);
            maxValue(temp);

            ans = Math.max(ans, Math.abs(temp.val - currMin));
            ans = Math.max(ans, Math.abs(temp.val - currMax));

        }

        return ans;
    }

    public void minValue(TreeNode root) {
        if (root == null) {
            return;
        }

        currMin = Math.min(currMin, root.val);

        minValue(root.left);
        minValue(root.right);

    }

    public void maxValue(TreeNode root) {
        if (root == null) {
            return;
        }

        currMax = Math.max(currMax, root.val);

        maxValue(root.left);
        maxValue(root.right);

    }
}
/*
  int ans  = 0;
    public int maxAncestorDiff(TreeNode root) {
       dfs(root, root.val, root.val);
        return ans;
    }
    public void dfs(TreeNode node, int min, int max){
        if(node  == null) return;
        min  = Math.min(min, node.val);
        max = Math.max(max, node.val);
        ans = Math.max(ans, max - min);
        dfs(node.left, min , max);
        dfs(node.right, min, max);
    }
*/