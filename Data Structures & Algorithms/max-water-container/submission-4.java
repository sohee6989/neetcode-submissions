class Solution {
    public int maxArea(int[] heights) {
        int maxAmount = 0;

        int l = 0;
        int r = heights.length - 1;

        while (l < r){
            int width = r - l;
            int amount = width * Math.min(heights[l], heights[r]);
            maxAmount = Math.max(maxAmount, amount);
            if (heights[l] > heights[r]) {
                r--;
            } else {
                l++;
            }
        }

        return maxAmount;
    }
}
