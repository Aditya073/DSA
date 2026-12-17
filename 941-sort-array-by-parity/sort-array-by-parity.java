class Solution {
    public int[] sortArrayByParity(int[] nums) {
        if (nums.length == 1)
            return nums;

        int evenPrt = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                if (i == evenPrt)
                    continue;
                int temp = nums[evenPrt];
                nums[evenPrt] = nums[i];
                nums[i] = temp;

                evenPrt++;
                i--;

            }
        }

        return nums;
    }
}