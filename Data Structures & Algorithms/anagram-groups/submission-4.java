class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String, List<String>> map = new HashMap<>();
       for(String s: strs){
        char[] key = s.toCharArray();
        Arrays.sort(key);
        String sortedKey = new String(key);
        map.putIfAbsent(sortedKey, new ArrayList<>());
        map.get(sortedKey).add(s);
       }
       return new ArrayList<>(map.values());
    }
}
