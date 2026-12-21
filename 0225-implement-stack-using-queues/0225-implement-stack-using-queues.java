class MyStack {
     Queue<Integer> q;
     Queue<Integer> h ;
    public MyStack() {
        q = new LinkedList<>();
        h = new LinkedList<>();
    }
    
    public void push(int x) {
        while(q.size()>0){
            h.offer(q.poll());
        }
        q.offer(x);
        while(h.size()>0){
            q.offer(h.poll());
        }
    }
    
    public int pop() {
        return q.poll();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return q.isEmpty();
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