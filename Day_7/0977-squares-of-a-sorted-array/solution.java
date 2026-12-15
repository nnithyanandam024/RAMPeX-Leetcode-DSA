class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int low = 0;
        int high = n - 1;
        int pos = n - 1;
        while (low <= high) {
            int leftSquare = nums[low] * nums[low];
            int rightSquare = nums[high] * nums[high];
            if (leftSquare > rightSquare) {
                result[pos] = leftSquare;
                low++;
            } else {
                result[pos] = rightSquare;
                high--;
            }
            pos--;
        }
        return result;
    }
}
