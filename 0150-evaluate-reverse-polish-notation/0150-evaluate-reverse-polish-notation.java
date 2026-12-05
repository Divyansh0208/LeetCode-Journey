class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[tokens.length];
        int top = 0;
        for(String i : tokens) {
            char c = i.charAt(0);
            if(c=='+') {
                int b = stack[--top], a = stack[--top];
                stack[top++] = a+b;
            } else if(c=='-' && i.length()==1) {
                int b = stack[--top], a = stack[--top];
                stack[top++] = a-b;
            } else if(c=='*') {
                int b = stack[--top], a = stack[--top];
                stack[top++] = a*b;
            } else if(c=='/') {
                int b = stack[--top], a = stack[--top];
                stack[top++] = a/b;
            } else stack[top++] = Integer.parseInt(i);
        }
        return stack[0];
    }
}