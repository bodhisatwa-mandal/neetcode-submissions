class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for(String s: strs) {
            char[] chArr = s.toCharArray();
            Arrays.sort(chArr);
            String sortedStr = new String(chArr);
            res.putIfAbsent(sortedStr, new ArrayList<>());
            res.get(sortedStr).add(s);
        }
        return new ArrayList<>(res.values());
    }
}
