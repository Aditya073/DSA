class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k <= 1) return 0;
        int left = 0;
        int ans = 0;

        for(int right = 0; right < nums.length; right++){
            int product = calProduct(left, right, nums);

            while(product >= k && left < right){
                product = product / nums[left];
                left++;
            }

            if(product < k){
                ans += right - left + 1;
            }

        }
        return ans;
    }
    public int calProduct(int left, int right, int[] nums){
        int currProduct = 1;

        while(left <= right){
            currProduct *= nums[left];
            left++;
        }
        return currProduct;
    }
}