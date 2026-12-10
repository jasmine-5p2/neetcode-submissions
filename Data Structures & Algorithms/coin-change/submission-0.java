class Solution {
    public int coinChange(int[] coins, int amount) {

        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];

        int INF = amount + 1;

        for (int j = 1; j <= amount; j++) {
            dp[0][j] = INF;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {

                int notTake = dp[i - 1][j];

                int take = INF;

                if (coins[i - 1] <= j) {
                    take = 1 + dp[i][j - coins[i - 1]];
                }

                dp[i][j] = Math.min(take, notTake);
            }
        }

        return dp[n][amount] == INF ? -1 : dp[n][amount];
    }
}