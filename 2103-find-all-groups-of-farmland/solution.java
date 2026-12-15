class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                if (land[r][c] == 0) continue;

             
                if (r > 0 && land[r - 1][c] == 1) continue;
                if (c > 0 && land[r][c - 1] == 1) continue;

                int bottom = r;
                int right = c;

                
                while (bottom + 1 < m &&
                       land[bottom + 1][c] == 1) {
                    bottom++;
                }

             
                while (right + 1 < n &&
                       land[r][right + 1] == 1) {
                    right++;
                }

                result.add(new int[]{r, c, bottom, right});
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}