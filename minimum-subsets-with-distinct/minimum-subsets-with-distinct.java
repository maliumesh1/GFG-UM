class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        for (int num : arr) {
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);
            maxFreq = Math.max(maxFreq, freq);
        }
        return maxFreq;
    }
}