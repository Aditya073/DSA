import java.util.*;

class Solution {
    public long countSubarrays(int[] nums, long k) {

        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();

        long ans = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            // Maintain increasing deque (minimum)
            while (!minDeque.isEmpty() &&
                    nums[minDeque.peekLast()] > nums[right]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(right);

            // Maintain decreasing deque (maximum)
            while (!maxDeque.isEmpty() &&
                    nums[maxDeque.peekLast()] < nums[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            // Shrink window if cost exceeds k
            while ((long) (nums[maxDeque.peekFirst()] - (long) nums[minDeque.peekFirst()]) * (right - left + 1) > k) {

                left++;

                // Remove indices outside window
                while (!minDeque.isEmpty() && minDeque.peekFirst() < left) {
                    minDeque.pollFirst();
                }

                while (!maxDeque.isEmpty() && maxDeque.peekFirst() < left) {
                    maxDeque.pollFirst();
                }
            }

            ans += right - left + 1;
        }

        return ans;
    }
}