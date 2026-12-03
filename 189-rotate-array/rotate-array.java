class Solution {
    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        if (k == 0 || nums.length == 1) return;

        swap(nums, k);
        return;
    }

    public int[] swap(int[] nums, int k) {
        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
        // 7,6,5,4,3,2,1
        int l2 = 0;
        k--;
        int r2 = k + 1;
        while (l2 < k) { // first k elements
            int temp = nums[l2];
            nums[l2] = nums[k];
            nums[k] = temp;
            l2++;
            k--;
        } // 5,6,7,4,3,2,1

        int last = nums.length - 1;
        while (r2 < last) { // last k elements
            int temp = nums[r2];
            nums[r2] = nums[last];
            nums[last] = temp;
            r2++;
            last--;
        } // 5,6,7,1,2,3,4

        return nums;
    }
}