
class Solution {

    public int solvecherryPickup(int[][] grid,
                                 int m, int c1, int c2,
                                 int[][][] dp) {

        int n = grid[0].length;

        // 1. Boundary condition
        if(c1 < 0 || c1 >= n ||
           c2 < 0 || c2 >= n) {
            return -100000;
        }

        // 2. Base case
        if(m == grid.length - 1) {

            if(c1 == c2)
                return grid[m][c1];

            return grid[m][c1] + grid[m][c2];
        }

        // 3. Memoization
        if(dp[m][c1][c2] != -1)
            return dp[m][c1][c2];

        // 4. Current cherries
        int sum = grid[m][c1];

        if(c1 != c2) {
            sum += grid[m][c2];
        }

        int ans = -100000;

        // 5. Nine possible movements
        for(int i = -1; i <= 1; i++) {

            for(int j = -1; j <= 1; j++) {

                int temp = solvecherryPickup(grid, m+1, c1+i, c2+j, dp);
                ans = Math.max(ans, temp);
            }
        }
        return dp[m][c1][c2] = sum + ans;
    }

    public int cherryPickup(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][][] dp = new int[m][n][n];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solvecherryPickup(grid, 0, 0, n-1, dp);
    }
}
