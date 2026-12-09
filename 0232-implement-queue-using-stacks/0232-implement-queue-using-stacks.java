class MyQueue {
    private Stack<Integer> a,b;
    public MyQueue(){
        a=new Stack<>();
        b=new Stack<>();
    }
    public void push(int x) {
        while(!a.empty()) b.push(a.pop());
        a.push(x);
        while(!b.empty()) a.push(b.pop());
    }
    public int pop() {
        return a.pop();
    }
    public int peek() {
        return a.peek();
    }
    public boolean empty() {
        return a.empty();
    }
}