class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        if (m > n) {
            return false;
        }
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        for (int i = 0; i < m; i++) {
            freq1[s1.charAt(i) - 'a']++;
        }
        int left = 0;
        for (int right = 0; right < n; right++) {
            freq2[s2.charAt(right) - 'a']++;
            if (right - left + 1 > m) {
                freq2[s2.charAt(left) - 'a']--;
                left++;
            }
            if (Arrays.equals(freq1, freq2)) {
                return true;
            }
        }
        return false;
    }
}
