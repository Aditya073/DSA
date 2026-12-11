class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int j = 0; j < ans.length; j++) {
            ans[j] = -1;
        }

        for (int i = 0; i < nums.length; i++) {
            while (true) {
                if (stack.isEmpty()) {
                    stack.push(i);
                    break;
                }

                int index = stack.peek();

                if (nums[i] > nums[index]) {
                    ans[index] = nums[i];
                    stack.pop();
                } else {
                    stack.push(i);
                    break;
                }
            }

        }

        for (int i = 0; i < nums.length; i++) {

            while (true) {
                if (stack.isEmpty()) {
                    stack.push(i);
                    break;
                }

                int index = stack.peek();

                if (nums[i] > nums[index]) {
                    ans[index] = nums[i];
                    stack.pop();
                } else {
                    stack.push(i);
                    break;
                }
            }
        }

        return ans;

    }
}