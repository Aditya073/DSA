class Solution {
    public String removeDuplicates(String s) {
        if(s.length() == 1) return s;
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (!stack.isEmpty() && c == stack.peek()) {
                stack.pop();

            } else {
                stack.push(s.charAt(i));
            }
        }

        StringBuilder ans = new StringBuilder();
        while (!stack.isEmpty()) {
            ans.append(stack.pop());
        }
        return ans.reverse().toString();
    }
}