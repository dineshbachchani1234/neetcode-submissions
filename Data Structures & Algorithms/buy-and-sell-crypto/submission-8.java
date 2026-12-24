class Solution {
    public int maxProfit(int[] prices) {
        int res=0;
        int l=0;
        int r=1;
        while(r<prices.length){
            //avoid negative
            if(prices[r]>prices[l]){
                int profit=prices[r]-prices[l];
                res=Math.max(res, profit);
            }
            else{
                l=r;
            }
            r++;
        }
        return res;
    }
}
