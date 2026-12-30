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
    HashMap<Integer, Integer> map = new HashMap<>();

    public int[] findFrequentTreeSum(TreeNode root) {
        traversal(root);
        int maxFreq = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            maxFreq = Math.max(maxFreq, entry.getValue());
        }

        List<Integer> list = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == maxFreq) {
                list.add(entry.getKey());
            }
        }

        int[] ans = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }

    public void traversal(TreeNode root) {
        if (root == null)
            return;

        // fun call for root
        int currSum = callSum(root);
        map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        // reset the val
        currSum = 0;

        traversal(root.left);
        traversal(root.right);
    }

    public int callSum(TreeNode root) {
        if (root == null)
            return 0;

        int sum = root.val;

        sum += callSum(root.left);
        sum += callSum(root.right);

        return sum;
    }
}