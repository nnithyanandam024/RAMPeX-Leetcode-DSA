class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        if (hour <= dist.length - 1) {
            return -1;
        }
        int low = 1;
        int high = 10000000;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            double time = 0.0;
            for (int i = 0; i < dist.length - 1; i++) {
                time += (dist[i] + mid - 1) / mid;
            }
            time += (double) dist[dist.length - 1] / mid;
            if (time <= hour) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
