class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] seen = new boolean[1001];
        for (int i = 0; i < nums1.length; i++) {
            seen[nums1[i]] = true;
        }
        int[] temp = new int[nums2.length];
        int count = 0;
        for (int i = 0; i < nums2.length; i++) {
            int val = nums2[i];
            if (seen[val]) {
                temp[count] = val;
                count++;
                seen[val] = false;
            }
        }
        int[] ans = new int[count];
        for (int i = 0; i < count; i++) {
            ans[i] = temp[i];
        }
        return ans;
    }
}
