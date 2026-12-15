import java.util.*;

class Solution {

    int lastRow, lastCol;

    void dfs(int i, int j, int[][] land) {

        if (i < 0 || j < 0 || i >= land.length ||
            j >= land[0].length || land[i][j] == 0) {
            return;
        }

        land[i][j] = 0;

        lastRow = Math.max(lastRow, i);
        lastCol = Math.max(lastCol, j);

        dfs(i + 1, j, land);
        dfs(i - 1, j, land);
        dfs(i, j + 1, land);
        dfs(i, j - 1, land);
    }

    public int[][] findFarmland(int[][] land) {

        ArrayList<int[]> ans = new ArrayList<>();

        int n = land.length;
        int m = land[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (land[i][j] == 1) {

                    int firstRow = i;
                    int firstCol = j;

                    lastRow = i;
                    lastCol = j;

                    dfs(i, j, land);

                    ans.add(new int[]{
                        firstRow, firstCol, lastRow, lastCol
                    });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}