class Solution {
    public long countSubarrays(int[] nums, long k) {

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        long ans = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            minHeap.offer(new int[] { nums[right], right });
            maxHeap.offer(new int[] { nums[right], right });

            while (true) {
                while (!minHeap.isEmpty() && minHeap.peek()[1] < left)
                    minHeap.poll();

                while (!maxHeap.isEmpty() && maxHeap.peek()[1] < left)
                    maxHeap.poll();

                long cost = ((long) maxHeap.peek()[0] - minHeap.peek()[0])
                        * (right - left + 1);

                if (cost <= k)
                    break;

                left++;
            }

            ans += right - left + 1;
        }

        return ans;
    }
}