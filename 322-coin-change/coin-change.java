// class Solution {

//     int solve(int[] coins, int amount, int[][] dp, int n) {

//         if(amount == 0) return 0;

//         if(n == 0) return 1000000;

//         if(dp[n][amount] != -1) {
//             return dp[n][amount];
//         }

//         if(coins[n-1] <= amount) {

//             // Pick: same coin can be used again
//             int pick = 1 + solve(coins, amount - coins[n-1], dp, n);

//             // Not Pick: move to previous coin
//             int notPick = solve(coins, amount, dp, n-1);

//             return dp[n][amount] = Math.min(pick, notPick);
//         }

//         else {
//             return dp[n][amount] = solve(coins, amount, dp, n-1);
//         }
//     }

//     public int coinChange(int[] coins, int amount) {

//         int[][] dp = new int[coins.length+1][amount+1];

//         for(int[] i : dp) {
//             Arrays.fill(i, -1);
//         }

//         int ans = solve(coins, amount, dp, coins.length);

//         return ans;
//     }
// }



class Solution {

   public int coinChange(int[] coins, int amount) {
    int n = coins.length;
     int[][] dp = new int[n+1][amount+1];
            
            for(int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }

        // Zero coins, positive amount = impossible
        for(int j = 1; j <= amount; j++) {
            dp[0][j] = 1000000;
        }
       

        for(int i = 1; i <= n; i++) {

            for(int j = 1; j <= amount; j++) {

                if(coins[i-1] <= j) {

                    int take = 1 +
                               dp[i][j-coins[i-1]];

                    int notTake = dp[i-1][j];

                    dp[i][j] = Math.min(take, notTake);
                }

                else {

                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        int ans = dp[n][amount];
        return ans >= 1000000 ? -1 : ans;
    }
}