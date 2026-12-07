class Solution {
    private int start=0;
    private int maxLength=0; 
    public String longestPalindrome(String s) {
        //loop to expand for each value as well as middle of two values
        //middle means expand for i and i+1, and normal means expand for i and i
        for(int i=0;i<s.length();i++){
            expand(s, i, i);
            expand(s, i, i+1);
        }
        //start can be 2 3 or anything, so maxLength can't be final index which value we need
        //so we need startLength+maxLength for second value(till substring)
        return s.substring(start, start+maxLength);
    }

    private void expand(String s, int l, int r){
        //that's loop condition, start, end and check both values equal or not
        while(l>=0&&r<s.length()&&s.charAt(l)==s.charAt(r)){
            //check if length is big or not, if big then only take
            if(r-l+1>maxLength){
                //assign the max length for final o/p
                maxLength=r-l+1;
                //assign start value as well
                start=l;
            }
            //keep expanding the window
            l--;
            r++;
        }
    }
}
