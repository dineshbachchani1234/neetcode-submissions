class Solution {
    public int numDecodings(String s) {
        int twoBack=1; //dp[0]
        int oneBack=s.charAt(0)=='0'?0:1; //dp[1] if 0 then not possible otherwise yes

        //loop starts from 2 till length of string
        for(int i=2;i<=s.length();i++){
            int current=0;
            //if last element is not zero, means we can take this element
            if(s.charAt(i-1)!='0'){
                current=current+oneBack;
            }
            //othereise we need to take the pair, 
            int pair=Integer.parseInt(s.substring(i-2, i));
            if(pair>=10 && pair<=26){
                current=current+twoBack;
            }
            twoBack=oneBack;
            oneBack=current;
        }
        return oneBack;
    }
}
