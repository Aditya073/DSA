class Solution {
    public int[] numberGame(int[] nums) {
        // empty arr
        if(nums.length == 0) return nums;
        PriorityQueue<Integer> minheap = new PriorityQueue<>();

        for(int i = 0; i < nums.length; i++){
            minheap.offer(nums[i]);
        }

        int i = 0;
        int[] arr = new int[nums.length];
        while(!minheap.isEmpty()){
            int first = minheap.poll();
            int second = minheap.poll();
            arr[i] = second;
            i += 1;
            arr[i] = first;
            i += 1;
        }
        return arr;
    }
}