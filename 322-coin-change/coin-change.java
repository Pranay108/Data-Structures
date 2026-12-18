class Solution {

    int solve(int[] coins, int amount, int[][] dp, int n) {

        if(amount == 0) return 0;

        if(n == 0) return 1000000;

        if(dp[n][amount] != -1) {
            return dp[n][amount];
        }

        if(coins[n-1] <= amount) {

            // Pick: same coin can be used again
            int pick = 1 + solve(coins, amount - coins[n-1], dp, n);

            // Not Pick: move to previous coin
            int notPick = solve(coins, amount, dp, n-1);

            return dp[n][amount] = Math.min(pick, notPick);
        }

        else {
            return dp[n][amount] = solve(coins, amount, dp, n-1);
        }
    }

    public int coinChange(int[] coins, int amount) {

        int[][] dp = new int[coins.length+1][amount+1];

        for(int[] i : dp) {
            Arrays.fill(i, -1);
        }

        int ans = solve(coins, amount, dp, coins.length);

        return ans >= 1000000 ? -1 : ans;
    }
}