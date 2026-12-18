class Solution {
    public int totalFruit(int[] arr) {
        int n = arr.length;
        int k = 2;
        int left = 0;
        int maxLen = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int right = 0; right < n; right++) {
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);
            if (map.size() > k) {
                map.put(arr[left], map.get(arr[left]) - 1);
                if (map.get(arr[left]) == 0) {
                    map.remove(arr[left]);
                }
                left++;
            }
            if (map.size() <= k) {
                int len = right - left + 1;
                maxLen = Math.max(maxLen, len);
            }
        }
        return maxLen;
    }
}
