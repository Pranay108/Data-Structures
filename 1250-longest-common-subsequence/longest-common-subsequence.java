// class Solution {
//     int ans =0;
//     int solve (int i , int j , String s1, String s2,int [][]dp){
//           if(i < 0 || j < 0) return 0;
//           if(dp[i][j]!=-1) return dp[i][j];
//           if(s1.charAt(i)==s2.charAt(j)){
//             return dp[i][j]=1 + solve(i-1,j-1,s1,s2,dp);
            
//           } 
//           else{
//             return dp[i][j]=Math.max(solve(i,j-1,s1,s2,dp),solve(i-1,j,s1,s2,dp));

//           }
          
//     }
//     public int longestCommonSubsequence(String text1, String text2) {
//             int i = text1.length();
//             int j = text2.length();
//             int [][] dp = new int [i+1][j+1];
//             for(int [] a : dp){
//                 Arrays.fill(a,-1);
//             }
//              return solve(i-1,j-1,text1,text2,dp);
             
//     }
// }


class Solution {
    public int longestCommonSubsequence(String text1, String text2) {

        int n = text1.length();
        int m = text2.length();

        int[][] dp = new int[n+1][m+1];

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= m; j++) {

                if(text1.charAt(i-1) == text2.charAt(j-1)) {

                    dp[i][j] = 1 + dp[i-1][j-1];

                } else {

                    dp[i][j] = Math.max(
                        dp[i-1][j],
                        dp[i][j-1]
                    );
                }
            }
        }

        return dp[n][m];
    }
}




