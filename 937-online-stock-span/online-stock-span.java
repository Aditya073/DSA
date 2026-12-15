class StockSpanner {
    ArrayList<Integer> list;

    public StockSpanner() {
        this.list = new ArrayList<>();
    }

    public int next(int price) {
        list.add(price);

      int count = 1; 
        for (int i = list.size() - 2; i >= 0; i--) {
            if(list.get(i) <= price){
                count++;
            }
            else{
                break;
            }
        }

        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */

 /*
 
class StockSpanner {
    Deque<int[]> stack = new ArrayDeque<>();

    public StockSpanner() {
        
    }

    public int next(int price) {
        int span = 1;

        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }

        stack.push(new int[]{price, span});

        return span;
    }
}

 Deque<Integer> stack = new ArrayDeque<>();
    ArrayList<Integer> list = new ArrayList<>();
    int[] ans = new int[100];

    public StockSpanner() {

    }

    public int next(int price) {
        list.add(price);

        stack.push(0);
        for (int i = 1; i < list.size(); i++) {

            while (!stack.isEmpty()) {
                int index = stack.peek();

                if (list.get(index) <= list.get(i)) {
                    ans[index] = i - index + 1;
                    stack.pop();
                } else {
                    break;
                }
            }

            stack.push(i);
        }

        stack.clear();
        list.clear();
        return ans[list.size()];
    }
 */