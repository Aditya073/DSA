class Solution {
    public int[] finalPrices(int[] prices) {
        int[] ans = new int[prices.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int j = 0; j < ans.length; j++) {
            ans[j] = prices[j];
        }

        for (int i = 0; i < prices.length; i++) {
            while (true) {
                if (stack.isEmpty()) {
                    stack.push(i);
                    break;
                }

                int index = stack.peek();

                if (prices[i] <= prices[index]) {
                    ans[index] = prices[index] - prices[i];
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