class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int i: nums) {
            freq.put(i, freq.getOrDefault(i, 0)+1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        for(int i: freq.keySet()) {
            maxHeap.offer(new int[]{freq.get(i), i});
            if(maxHeap.size()>k) {
                maxHeap.poll();
            }
        }
        int result[] = new int[k];
        for(int i=0; i<k; i++) {
            result[i] = maxHeap.poll()[1];
        }
        return result;
    }
}
