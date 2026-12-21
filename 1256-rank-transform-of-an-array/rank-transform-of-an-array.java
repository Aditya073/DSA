class Solution {
    public int[] arrayRankTransform(int[] arr) {
        PriorityQueue<int[]> minheap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        for (int i = 0; i < arr.length; i++) {
            minheap.offer(new int[] {arr[i], i});
        }

        int[] ans = new int[arr.length];
        int rank = 0;
        int prev = 0;

        while (!minheap.isEmpty()) {
            int[] temp = minheap.poll(); // 0 --> element, 1 --> index

            if (rank == 0 || temp[0] != prev) {
                rank++;
            }

            ans[temp[1]] = rank;
            prev = temp[0];

        }
        return ans;
    }
}