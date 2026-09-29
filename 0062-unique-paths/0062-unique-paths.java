class Solution {
    public int uniquePaths(int m, int n) {
     // Time Complexity kafi jada lg ja rhi hai  -- O(2^(m+n))

    //     return solve(0, 0, m, n);
    // }
    // public int solve(int i, int j, int m, int n) {
    //     // base case 
    //     if (i == m - 1 && j == n - 1) {
    //         return 1;
    //     }
    //     if (i == m || j == n) {
    //         return 0;
    //     }
    //     int down = solve(i + 1, j, m, n);
    //     int right = solve(i, j + 1, m, n);

    //     return down + right;
    // }

        long ans = 1;

        for (int i = 1; i <= m - 1; i++) {
            ans = ans * (n - 1 + i) / i;
        }
        return (int) ans;
    }
}
  