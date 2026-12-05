class Solution {

    public boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") ||
               s.equals("*") || s.equals("/");
    }

    public int evalRPN(String[] tokens) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {

            if (isOperator(tokens[i])) {

                int first = st.pop();
                int second = st.pop();

                int res = 0;

                switch (tokens[i]) {
                    case "+":
                        res = second + first;
                        break;

                    case "-":
                        res = second - first;
                        break;

                    case "*":
                        res = second * first;
                        break;

                    case "/":
                        res = second / first;
                        break;
                }

                st.push(res);
            } 
            else {
                st.push(Integer.parseInt(tokens[i]));
            }
        }

        return st.peek();
    }
}