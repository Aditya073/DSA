class Solution {
    public String decodeString(String s) {
        StringBuilder s1 = new StringBuilder();
        Deque<StringBuilder> sstack = new ArrayDeque<>();
        Deque<Integer> istack = new ArrayDeque<>();
        int val = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[') {
                sstack.push(s1);
                istack.push(val);

                val = 0;
                s1 = new StringBuilder();
            }
            else if (c == ']') {
                int n = istack.pop();
                StringBuilder s2 = sstack.pop();

                for (int j = 0; j < n; j++) {
                    s2.append(s1);
                }
                s1 = s2;
            }
            else if (Character.isDigit(c)) {
                // check for double and triple digit
                val = val * 10 + (c - '0');
            }
            else if (Character.isLetter(c)) {
                s1 = s1.append(c);
            }
        }

        return s1.toString();
    }
}
