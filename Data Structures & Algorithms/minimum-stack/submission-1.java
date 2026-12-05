class MinStack {

    public int min = Integer.MAX_VALUE;
    Stack<int[]> st;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int val) {

        if (st.isEmpty()) {
            min = val;
        } else {
            min = Math.min(min, val);
        }

        st.push(new int[]{val, min});
    }

    public void pop() {
        st.pop();

        if (st.isEmpty()) {
            min = Integer.MAX_VALUE;
        } else {
            min = st.peek()[1];
        }
    }

    public int top() {
        int[] res = st.peek();
        return res[0];
    }

    public int getMin() {
        int[] res = st.peek();
        return res[1];
    }
}