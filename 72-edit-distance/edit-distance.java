class Solution {
    static int solve(int i , int j, String word1, String word2,int [][] dp){
       if(dp[i][j] !=-1) return dp[i][j];
        if(i == word1.length() && j == word2.length()) return dp[i][j]=0;
        if(i == word1.length()) return dp[i][j]=word2.length()-j;
        if(j == word2.length()) return  dp[i][j]=word1.length()-i ;
         if(word1.charAt(i)==word2.charAt(j)){
             return dp[i][j]= solve(i+1,j+1,word1,word2,dp);
        }
        int insert =1+solve(i,j+1,word1,word2,dp);
        int delete = 1+solve(i+1,j,word1,word2,dp);
        int replace = 1+solve(i+1,j+1,word1,word2,dp);
        return dp[i][j]=Math.min(insert,Math.min(delete,replace));
    }
    public int minDistance(String word1, String word2) {
        
        int [] [] dp = new int [word1.length()+1][word2.length()+1];
        for(int [] a : dp){
            Arrays.fill(a,-1);
        }
        return solve(0,0,word1,word2,dp);

    }
}