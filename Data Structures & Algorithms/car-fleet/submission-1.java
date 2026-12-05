class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        
        //Storing position and speed together
        int[][] positionNspeed = new int[position.length][2];

        for(int i = 0 ; i < position.length ; i++){
            positionNspeed[i][0] = position[i];
            positionNspeed[i][1] = speed[i]; 
        }

        //sort in descending order
        Arrays.sort(positionNspeed, (a,b) -> Integer.compare(b[0],a[0]));

        Stack<Double> st = new Stack<>();

        for(int i = 0 ; i < position.length; i++){

            st.push((double) (target - positionNspeed[i][0]) / positionNspeed[i][1]);

            if(st.size() >= 2 && st.peek() <= st.get(st.size() - 2)){
                st.pop();
            }

            
        }
        return st.size();
    }
}
