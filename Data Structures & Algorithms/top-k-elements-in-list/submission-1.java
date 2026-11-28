class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int i: nums) {
            freq.put(i, freq.getOrDefault(i, 0)+1);
        }
        List<int[]> sortedList = new ArrayList<>();
        for(int i: freq.keySet()) {
            int temp[] = new int[2];
            temp[0] = freq.get(i);
            temp[1] = i;
            sortedList.add(temp);
        }
        sortedList.sort((a,b) -> Integer.compare(b[0], a[0]));
        int result[] = new int[k];
        for(int i=0; i<k; i++) {
            result[i] = sortedList.get(i)[1];
        }
        return result;
    }
}
