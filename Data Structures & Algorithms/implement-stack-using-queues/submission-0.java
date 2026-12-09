class MyStack {

    Deque<Integer> que;

    public MyStack() {
        this.que = new ArrayDeque<>();
    }
    
    public void push(int x) {
        que.push(x);
    }
    
    public int pop() {
        return que.pop();
    }
    
    public int top() {
        return que.peek();
    }
    
    public boolean empty() {
        return que.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */