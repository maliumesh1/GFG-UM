
class Solution {
    public long subarrayRanges(int[] arr) {
        return sumOfMax(arr) - sumOfMin(arr);
    }

    private long sumOfMax(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] <= arr[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();

                long count = (long) (mid - left) * (i - mid);
                sum += (long) arr[mid] * count;
            }

            if (i < n) st.push(i);
        }

        return sum;
    }

    private long sumOfMin(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] >= arr[i])) {

                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();

                long count = (long) (mid - left) * (i - mid);
                sum += (long) arr[mid] * count;
            }

            if (i < n) st.push(i);
        }

        return sum;
    }
}
