class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<int[]> minheap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int rows = matrix.length, cols = matrix[0].length;

        for (int i = 0; i < Math.min(rows, k); i++) {
            minheap.offer(new int[] {
                    matrix[i][0], i, 0
            });
        }

        for (int i = 1; i <= k - 1; i++) {
            int[] min = minheap.poll();

            int val = min[0], row = min[1], col = min[2];

            if(col < cols - 1){
                minheap.offer(new int[] {
                    matrix[row][col + 1], row, col + 1
                });
            }

        }

        return minheap.peek()[0];
    }
}
/*          Space and Time complexities are n^2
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

*/