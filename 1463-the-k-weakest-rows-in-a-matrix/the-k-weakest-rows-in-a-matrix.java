class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1];
            }
            return b[0] - a[0];
        });
        int[] ans = new int[k];

        for (int i = 0; i < mat.length; i++) {

            // Binary search to count soldiers
            int left = 0;
            int right = mat[i].length;

            while (left < right) {
                int mid = left + (right - left) / 2;

                if (mat[i][mid] == 1) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            int soldiers = left;

            maxHeap.offer(new int[]{soldiers, i});

            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        for (int i = k - 1; i >= 0; i--) {
            ans[i] = maxHeap.poll()[1];
        }
        return ans;
    }
}
