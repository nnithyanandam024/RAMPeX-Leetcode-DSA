class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();
        int[] freq = new int[256];
        for (int i = 0; i < n; i++) {
            freq[t.charAt(i)]++;
        }
        int left = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int startIndex = -1;
        for (int right = 0; right < m; right++) {
            char ch = s.charAt(right);
            if (freq[ch] > 0) {
                count++;
            }
            freq[ch]--;
            while (count == n) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    startIndex = left;
                }
                char leftChar = s.charAt(left);
                freq[leftChar]++;
                if (freq[leftChar] > 0) {
                    count--;
                }
                left++;
            }
        }
        return startIndex == -1 ? "" : s.substring(startIndex, startIndex + minLen);
    }
}
