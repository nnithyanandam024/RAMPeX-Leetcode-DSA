class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;
        for (int i = 0; i < nums.length; i++) {
            low = Math.max(low, nums[i]);
            high += nums[i];
        }
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int parts = 1;
            int currentSum = 0;
            for (int i = 0; i < nums.length; i++) {
                if (currentSum + nums[i] > mid) {
                    parts++;
                    currentSum = nums[i];
                } else {
                    currentSum += nums[i];
                }
            }
            if (parts <= k) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}