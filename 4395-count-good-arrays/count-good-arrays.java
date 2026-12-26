class Solution {
    public int countGoodArrays(int[] nums) {

        int n = nums.length;
        int mod = 1000000007;

        long[][] dp = new long[n][102];

        // Base Case
        for (int j = 1; j <= nums[0]; j++) {
            dp[0][j] = 1;
        }

        // Tabulation
        for (int i = 1; i < n; i++) {

            for (int j = 1; j <= nums[i]; j++) {

                dp[i][j] = (
                    dp[i-1][j-1] +
                    dp[i-1][j] +
                    dp[i-1][j+1]
                ) % mod;

            }
        }

        // Final Answer
        long ans = 0;

        for (int j = 1; j <= nums[n-1]; j++) {
            ans = (ans + dp[n-1][j]) % mod;
        }

        return (int) ans;
    }
}