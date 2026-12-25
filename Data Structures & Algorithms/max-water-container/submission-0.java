class Solution {
    public int maxArea(int[] heights) {
        int left = 0, right = heights.length-1;
        int max_vol = Integer.MIN_VALUE;
        while(left<right) {
            int vol = Math.min(heights[left], heights[right])*(right-left);
            if(vol>max_vol) {
                max_vol=vol;
            }
            if(heights[left]<=heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return max_vol;
    }
}
