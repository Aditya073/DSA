class Solution {
    public String removeDuplicateLetters(String s) {
        StringBuilder ans = new StringBuilder();
        Deque<Integer> stack = new ArrayDeque<>();

        // Store the last occurrence of every character
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), i);
        }

        // Track characters already present in the stack
        boolean[] seen = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            // Skip if character is already in stack
            if (seen[curr - 'a']) {
                continue;
            }

            // Remove larger characters if they appear again later
            while (!stack.isEmpty()
                    && s.charAt(stack.peek()) > curr
                    && map.get(s.charAt(stack.peek())) > i) {

                int removed = stack.pop();
                seen[s.charAt(removed) - 'a'] = false;
            }

            stack.push(i);
            seen[curr - 'a'] = true;
        }

        while (!stack.isEmpty()) {
            ans.append(s.charAt(stack.pop()));
        }

        return ans.reverse().toString();
    }
}