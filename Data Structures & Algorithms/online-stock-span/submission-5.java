class StockSpanner {
    Deque<int[]> stack;

    public StockSpanner() {
        this.stack = new ArrayDeque<>();
    }
    
    public int next(int price) {
        int counter = 0;
        
        if (stack.isEmpty()) {
            stack.push(new int[]{price, 1});
            return 1;
        }
       
        if ((price >= stack.peek()[0])) {
            counter = 1;
            while (!stack.isEmpty() && price >= stack.peek()[0]) {
                counter += stack.pop()[1];
            }
            stack.push(new int[]{price, counter});
            return counter;
        }
        

        if (price < stack.peek()[0]) {
            stack.push(new int[]{price, 1});
            return 1;
        }
        return -1;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */