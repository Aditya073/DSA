class Solution {
    public int maxProduct(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int max = Integer.MIN_VALUE;
        int pre = 1;
        int suf = 1;

        for (int i = 0, j = nums.length - 1; i < nums.length; i++, j--) {
            pre *= nums[i];
            suf *= nums[j];

            max = Math.max(max, pre);
            max = Math.max(max, suf);

            if (pre == 0) {
                pre = 1;
            }
            if (suf == 0) {
                suf = 1;
            }
        }

        return max;
    }
}