class Solution {

    boolean pal(int i, int j, String s1) {

        if (i >= j) return true;

        if (s1.charAt(i) == s1.charAt(j)) {
            return pal(i + 1, j - 1, s1);
        }

        return false;
    }

    public String longestPalindrome(String s1) {

        int n = s1.length();
        int maxL = 0;
        int sp = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                if (pal(i, j, s1)) {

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