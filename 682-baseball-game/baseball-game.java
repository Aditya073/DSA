class Solution {
    public int calPoints(String[] operations) {
        int ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("C")) {
                stack.pop();
            } else if (operations[i].equals("D")) {
                int num = stack.peek();
                num *= 2;
                stack.push(num);
            } else if (operations[i].equals("+")) {
                int num1 = stack.pop();
                int num2 = stack.peek();
                stack.push(num1);

                stack.push(num1 + num2);
            } else {
                stack.push(Integer.valueOf(operations[i]));
            }
        }

        if (stack.isEmpty())
            return ans;

        while (!stack.isEmpty()) {
            System.out.println(stack.peek());
            ans += stack.pop();
        }
        return ans;
    }
}