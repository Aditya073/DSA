class Solution {
    public int maxProduct(int[] nums) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for(int i = 0; i < nums.length; i++){
            minHeap.offer(nums[i]);

            while(minHeap.size() > 2){
                minHeap.poll();
            }
        }

        return (minHeap.poll() - 1) * (minHeap.poll() - 1);
    }
}