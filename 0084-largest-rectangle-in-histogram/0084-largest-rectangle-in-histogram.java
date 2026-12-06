class Solution {
    public int largestRectangleArea(int[] heights) {
        int ans = 0;
        int[] pre = new int[heights.length];
        int[] post = new int[heights.length];
        Arrays.fill(post, heights.length);
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < heights.length; i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                post[st.peek()] = i;
                st.pop();
            }
            pre[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        for(int i = 0; i < heights.length; i++){
            int width = post[i] - pre[i] - 1;
            ans = Math.max(ans, heights[i] * width);
        }
        return ans;
    }
}