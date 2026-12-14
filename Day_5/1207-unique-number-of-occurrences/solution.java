class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int[] freq = new int[2001];
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i] + 1000]++;
        }
        boolean[] seenCount = new boolean[1001];
        for (int i = 0; i < 2001; i++) {
            int count = freq[i];
            if (count > 0) {
                if (seenCount[count]) {
                    return false;
                }
                seenCount[count] = true;
            }
        }
        return true;
    }
}
