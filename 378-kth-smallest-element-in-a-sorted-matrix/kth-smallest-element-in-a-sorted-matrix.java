class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>((a, b) -> b - a);
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[0].length; col++) {
                maxheap.offer(matrix[row][col]);

                while (maxheap.size() > k) {
                    maxheap.poll();
                }

            }

        }

        return maxheap.peek();
    }
}
