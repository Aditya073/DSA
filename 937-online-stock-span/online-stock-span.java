class StockSpanner {
    Deque<int[]> stack;

    public StockSpanner() {
        this.stack = new ArrayDeque<>();
    }

    public int next(int price) {
        int span = 1;

        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }
        // peek of the stack store the largest price so far and its span value
        stack.push(new int[] { price, span });
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */

/*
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
*/