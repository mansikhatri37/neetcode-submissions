class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        //push the current index, if current idx's temperature > st element's temperature, then u need to keep removing it from stack since we got that element's temperature

        int result[] = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for(int i = 0 ; i < temperatures.length ; i++){

            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int idx = stack.pop();
                result[idx] = i - idx;
            }

            stack.push(i);
        }

        return result;
    }
}
