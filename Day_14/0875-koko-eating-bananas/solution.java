class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxi = 0;
        for (int i = 0; i < piles.length; i++) {
            maxi = Math.max(maxi, piles[i]);
        }
        int low = 1;
        int high = maxi;
        while (low < high) {
            int mid = low + (high - low) / 2;
            long total = 0;
            for (int i = 0; i < piles.length; i++) {
                int pile = piles[i];
                total += (pile + mid - 1) / mid;
            }
            if (total <= h) {
                high = mid; // valid speed,try slower on the left
            } else {
                low = mid + 1; // too slow,need a faster speed
            }
        }
        return low;
    }
}
