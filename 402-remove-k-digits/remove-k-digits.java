class Solution {
    public String removeKdigits(String num, int k) {
        if (k == num.length())
            return "0";
        Deque<Integer> stack = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();

        stack.push(0);
        for (int i = 1; i < num.length(); i++) {
            char top = num.charAt(stack.peek());
            char curr = num.charAt(i);

            while (!stack.isEmpty() && k > 0 && num.charAt(stack.peek()) > curr) {
                stack.pop();
                k--;
            }

            stack.push(i);

        }

        while (!stack.isEmpty() && k > 0) {
            stack.pop();
            k--;
        }
        while (!stack.isEmpty()) {
            ans.append(num.charAt(stack.pop()));
        }

        ans = ans.reverse();

        while (ans.length() > 1 && ans.charAt(0) == '0') {
            ans.deleteCharAt(0);
        }
        return ans.length() == 0 ? "0" : ans.toString();
    }
}
