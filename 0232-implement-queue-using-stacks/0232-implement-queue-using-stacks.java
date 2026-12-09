class MyQueue {
    Stack<Integer>a,b;
    public MyQueue() {
       a=new Stack<>();
       b=new Stack<>(); 
    }
    public void push(int x) {
        while(!b.isEmpty()) a.push(b.pop());
        a.push(x);
    }
    public int pop() {
        while(!a.isEmpty()) b.push(a.pop());
        return b.pop();
    }
    public int peek() {
        while(!a.isEmpty()){
            b.push(a.pop());
        }
        return b.peek();
    }
    public boolean empty() {
        if(a.isEmpty() && b.isEmpty()) return true;
        else return false;   
    }
}