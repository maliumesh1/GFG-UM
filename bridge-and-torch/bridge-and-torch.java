class Solution {
    public int minTime(int[] times) {
        // code here
        Arrays.sort(times);
        int n = times.length;
        int sum = 0;

        while (n > 3) {
            int strategy1 = times[1] + times[0] + times[n - 1] + times[1];
            int strategy2 = times[0] + times[n - 1] + times[0] + times[n - 2];
            sum += Math.min(strategy1, strategy2);
            n -= 2;
        }
        if (n == 3) {
            sum += times[0] + times[1] + times[2];
        } else if (n == 2) {
            sum += times[1];
        } else if (n == 1) {
            sum += times[0];
        }
        return sum;
    }
}