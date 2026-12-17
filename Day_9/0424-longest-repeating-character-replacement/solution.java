class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int i = 0;
        int maxFreq = 0;
        int maxi = 0;
        for (int j = 0; j < n; j++) {
            char ch = s.charAt(j);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);
            while ((j - i + 1) - maxFreq > k) {
                char d = s.charAt(i);
                freq[d - 'A']--;
                i++;
            }
            int len = j - i + 1;
            maxi = Math.max(maxi, len);
        }
        return maxi;
    }
}
