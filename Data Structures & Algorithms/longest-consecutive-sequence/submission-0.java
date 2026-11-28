class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i: nums) {
            set.add(i);
        }
        int maxCount=0;
        for(int i: set) {
            if(set.contains(i-1)) {
                continue;
            }
            int count=0, j=i;
            while(true) {
                count++;
                j++;
                if(!set.contains(j)) {
                    break;
                }
            }
            if(maxCount<count) {
                maxCount=count;
            }
        }
        return maxCount;
    }
}
