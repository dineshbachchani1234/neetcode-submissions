class Solution {
    public int firstUniqChar(String s) {
        int freq[] = new int[26];
        //first pass
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        //second pass
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1){
                return i;
            }
        }
        return -1;
    }
}