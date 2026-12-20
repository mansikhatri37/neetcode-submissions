class Solution {
    public int jump(int[] nums) {
        
        int l = 0;
        int r = 0;
        int n = nums.length;
        int farthest = 0;
        int jump = 0;

        while(r < n-1){

            //in the given range {l -> r} , find the farthest you can go
            for(int i = l ; i <= r; i++){

                farthest = Math.max(farthest, i + nums[i]);
            }

            //update the new l
            l = r + 1;

            //update the new r
            r = farthest;

            //update the jumps
            jump = jump + 1;
        }

        return jump;
    }
}
