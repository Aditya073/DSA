class Solution {
    public int minOperations(String[] logs) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < logs.length; i++) {
            if (logs[i].equals("../")){
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
            else if (logs[i].equals("./")){
                continue;
            } else {
                System.out.println(i);
                stack.push(1);
            }
        }
       
        return stack.size();
    }
}