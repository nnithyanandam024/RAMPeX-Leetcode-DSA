class Solution {
    public int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] ans = new int[n];
        prefix[0] = arr[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * arr[i];
        }
        suffix[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * arr[i];
        }
        for (int i = 0; i < n; i++) {
            int leftProduct = (i == 0) ? 1 : prefix[i - 1];
            int rightProduct = (i == n - 1) ? 1 : suffix[i + 1];
            ans[i] = leftProduct * rightProduct;
        }
        return ans;
    }
}
