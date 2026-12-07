class Solution {
    public int rob(int[] nums) {
        //same problem as houseRobber 1, just remove the circle dependency, and call houseRobber 2 times
        int n=nums.length;
        //base condition
        if(n==1){
            return nums[0];
        }
        //call two times for different range
        return Math.max(
            houseRobber(nums, 0, n-2),
            houseRobber(nums, 1, n-1)
        );
    }

    //same method as house robber 1 with range
    private int houseRobber(int[] nums, int start, int end){
        int twoBack=0;
        int oneBack=0;

        for(int i=start;i<=end;i++){
            int current=Math.max(oneBack, twoBack+nums[i]);
            twoBack=oneBack;
            oneBack=current;
        }
        return oneBack;
    }
}
