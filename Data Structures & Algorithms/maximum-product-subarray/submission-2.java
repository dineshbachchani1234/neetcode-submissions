class Solution {
    public int maxProduct(int[] nums) {
        //assign first value as max, min, result
        int curMax=nums[0];
        int curMin=nums[0];
        int result=nums[0];

        //start loop, and keep curMax in some temp var, so we do not loose that
        for(int i=1;i<nums.length;i++){
            int n=nums[i];
            int prevMax=curMax;

            //find the max and min
            curMax=Math.max(n, Math.max(n*prevMax, n*curMin));
            curMin=Math.min(n, Math.min(n*prevMax, n*curMin));
            result=Math.max(curMax, result);
        }
        return result;
    }
}
