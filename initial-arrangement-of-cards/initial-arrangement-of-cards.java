class Solution {
  static class FenwickTree {
    private final int n;
    private final int[] tree;
    FenwickTree(int n) {
      this.n = n;
      this.tree = new int[n + 1];
      for (int i = 1; i <= n; i++) {
        tree[i]++;
        int parent = i + (i & -i);
        if (parent <= n) {
          tree[parent] += tree[i];
        }
      }
    }
    void add(int idx, int delta) {
      for (int i = idx + 1; i <= n; i += i & -i) {
        tree[i] += delta;
      }
    }
    int findKth(int target) {
      int idx = 0;
      int bitMask = Integer.highestOneBit(n);
      for (int step = bitMask; step > 0; step >>= 1) {
        if (idx + step <= n && tree[idx + step] < target) {
          target -= tree[idx + step];
          idx += step;
        }
      }
      return idx;
    }
  }
  public ArrayList<Integer> rotation(int n) {
    int[] ans = new int[n];
    FenwickTree bit = new FenwickTree(n);
    int remaining = n;
    int pos = 0;
    for (int k = 1; k <= n; k++) {
      pos = (pos + k) % remaining;
      int slot = bit.findKth(pos + 1);
      ans[slot] = k;
      bit.add(slot, -1);
      remaining--;
    }
    ArrayList<Integer> result = new ArrayList<>(n);
    for (int val : ans) {
      result.add(val);
    }
    return result;
  }
}