import java.util.*;

class Solution {

    boolean solve(String s, String p, int i, int j, int[][] dp) {

        if(j == p.length()) return i == s.length();

        if(i == s.length()) {
            for(int k = j; k < p.length(); k++) {
                if(p.charAt(k) != '*') return false;
            }
            return true;
        }

        if(dp[i][j] != -1) return dp[i][j] == 1;

        boolean ans = false;

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {

            ans = solve(s, p, i+1, j+1, dp);
            dp[i][j] = ans ? 1 : 0;
            return ans;

        }

        else if(p.charAt(j) == '*') {

            ans = solve(s, p, i+1, j, dp) || 
                  solve(s, p, i, j+1, dp);
                  dp[i][j] = ans ? 1 : 0;
                  return ans;
        }

        return false;
    }

    public boolean isMatch(String s, String p) {

        int[][] dp = new int[s.length()+1][p.length()+1];

        for(int i = 0; i <= s.length(); i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(s, p, 0, 0, dp);
    }
}