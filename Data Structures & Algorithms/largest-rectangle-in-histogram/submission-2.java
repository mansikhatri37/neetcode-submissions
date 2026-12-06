class Solution {
    public int largestRectangleArea(int[] heights) {

        int n = heights.length;
        
        Stack<Integer> st = new Stack<>();
        int[] leftMost = new int[n];
        int[] rightMost = new int[n];

        for(int i = 0 ; i < n ; i++){

            leftMost[i] = -1;

            //keep removing elements from the stack until we get smaller element (left boundary)
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop(); 
            }

            if(!st.isEmpty()){
                leftMost[i] = st.peek(); //this is the leftmost boundary
            }
            st.push(i);
        }
 
        st.clear();

        for(int i = n-1 ; i >=0 ; i--){

            rightMost[i] = n;

            while(!st.isEmpty() && heights[st.peek()] >= heights[i]){
                st.pop();
            }

            if(!st.isEmpty()){
                //this is the rightmost boundary
                rightMost[i] = st.peek();
            }

            st.push(i);
        }

        //rightboundary - leftboundary
        int maxArea = 0;

        for(int i = 0 ; i < n ; i++){
            //remove the extra ones from the boundary
            leftMost[i] += 1;
            rightMost[i] -= 1; 

            maxArea = Math.max(maxArea, heights[i] * (rightMost[i] - leftMost[i] + 1));
        }

        return maxArea;
    }
}
