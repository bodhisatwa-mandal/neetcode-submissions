class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String s: strs){
            int freq[] = new int[26];
            for(int i=0; i<s.length(); i++) {
                freq[s.charAt(i)-'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int i=0; i<26; i++) {
                sb.append("#").append(freq[i]);
            }
            String keyStr = sb.toString();
            map.putIfAbsent(keyStr, new ArrayList<String>());
            map.get(keyStr).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
