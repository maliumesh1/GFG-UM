class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        int range = r - l + 1;

        // Check whether construction is possible
        if (n > 2 * range - 1) {
            return new int[]{-1};
        }

        // Minimum increasing part required
        int peakIndex = Math.max(1, n - range);

        int[] ans = new int[n];

        // Strictly increasing part
        for (int i = 0; i <= peakIndex; i++) {
            ans[i] = r - peakIndex + i;
        }

        // Strictly decreasing part
        for (int i = 1; i < n - peakIndex; i++) {
            ans[peakIndex + i] = r - i;
        }

        return ans;
    }
}

