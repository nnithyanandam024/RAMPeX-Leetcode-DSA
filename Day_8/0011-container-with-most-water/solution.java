class Solution {
    public int maxArea(int[] height) {
        int low = 0;
        int high = height.length - 1;
        int maxArea = 0;
        while (low < high) {
            int width = high - low;
            int minHeight = Math.min(height[low], height[high]);
            int area = width * minHeight;
            if (area > maxArea) {
                maxArea = area;
            }
            if (height[low] < height[high]) {
                low++;
            } else {
                high--;
            }
        }
        return maxArea;
    }
}
