class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        if (nums.length < 3)
            return 0;

        int left = 0;
        int ans = 0;
        int prevDiff = nums[1] - nums[0];

        for (int right = 2; right < nums.length; right++) {
            int diff = nums[right] - nums[right - 1];

            if (prevDiff != diff)
                left = right - 1;

            if (right - left + 1 >= 3)
                ans += right - left - 1;

            prevDiff = diff;
        }

        return ans;
    }
}
