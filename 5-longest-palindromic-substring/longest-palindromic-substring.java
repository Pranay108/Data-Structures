class Solution {

    boolean pal(int i, int j, String s1,int [][]dp) {

        if (i >= j) return true;
        if (dp[i][j] != -1) {
        return dp[i][j] ==1;
    }
        if (s1.charAt(i) == s1.charAt(j)) {
            if(pal(i + 1, j - 1, s1,dp)) dp[i][j] = 1;
            else dp[i][j] =0;
        }
        else dp[i][j] =0;

        return dp[i][j] == 1;
    }

    public String longestPalindrome(String s1) {

        int n = s1.length();
        int maxL = 0;
        int sp = 0;

         int [] [] dp = new int [n][n];

         for(int [] a : dp){
            Arrays.fill(a,-1);
         }

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                if (pal(i, j, s1,dp)) {

                    if (j - i + 1 > maxL) {
                        maxL = j - i + 1;
                        sp = i;
                    }
                }
            }
        }

        return s1.substring(sp, sp + maxL);
    }
}