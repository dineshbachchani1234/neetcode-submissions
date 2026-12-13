class Solution {
    //for count of pallindrome
    private int count=0;
    public int countSubstrings(String s) {
        for(int i=0;i<s.length();i++){
            expand(s, i, i);//odd: one character in middle
            expand(s, i, i+1);//even: gap 2 charatcer
        }
        return count;
    }

    private void expand(String s, int left, int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            count++;
            //moving left to left side, and right to right side
            left--;
            right++;
        }
    }
}
