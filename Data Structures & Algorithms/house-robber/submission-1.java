class Solution {
    public int rob(int[] nums) {
        //two DP values dp[i-1] and dp[i-2] instead of taking a array
        int twoBack=0;
        int oneBack=0;
        for(int num:nums){
            //take the max
            int current=Math.max(oneBack, twoBack+num);
            //increment
            twoBack=oneBack;
            oneBack=current;
        }
        //return
        return oneBack;
    }
}
