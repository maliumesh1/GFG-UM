 class Solution {

    public int minDecreasingSub(ArrayList<Integer> arr) {

        int n = arr.size();

        int[] tails = new int[n];

        int len = 0;



        for (int i = 0; i < n; i++) {

            int x = arr.get(i);

            int l = 0, h = len;

            while (l < h) {

                int mid = (l + h) >>> 1;

                if (tails[mid] <= x) {

                    l = mid + 1;

                } else {

                    h = mid;

                }

            }

            tails[l] = x;

            if (l == len) {

                len++;

            }

        }

        return len;

    }

}