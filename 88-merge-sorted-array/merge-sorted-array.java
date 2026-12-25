class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        solve(nums1, m, nums2, n, m + n - 1);
    }

    public void solve(int[] a, int m, int[] b, int n, int idx) {
        if (n == 0) {
            return;
        }

        if (m > 0 && a[m - 1] > b[n - 1]) {
            a[idx] = a[m - 1];
            solve(a, m - 1, b, n, idx - 1);
        } else {
            a[idx] = b[n - 1];
            solve(a, m, b, n - 1, idx - 1);
        }
    }
}