class Solution {
    public int calPoints(String[] operations) {
        int ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("C")) {
                stack.pop();
            } else if (operations[i].equals("D") && !stack.isEmpty()) {
                int num = Integer.valueOf(stack.peek());
                num *= 2;
                stack.push(num);
            } else if (operations[i].equals("+") && !stack.isEmpty()) {
                int num1 = Integer.valueOf(stack.pop());
                int num2 = stack.peek();
                stack.push(num1);

                stack.push(num1 + num2);
            } else {
                int val = Integer.valueOf(operations[i]);
                stack.push(val);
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