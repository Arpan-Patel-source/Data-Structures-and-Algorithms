class Solution {
    public int[][] findFarmland(int[][] land)
    {
        List<int[]> result = new ArrayList<>();
        int rows = land.length;
        int cols = land[0].length;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (land[r][c] == 0 || (r > 0 && land[r - 1][c] == 1) || (c > 0 && land[r][c - 1] == 1)) {
                    continue;
                }

                int bottomRow = r;
                int rightCol = c;

                while (bottomRow + 1 < rows && land[bottomRow + 1][c] == 1) {
                    bottomRow++;
                }
                while (rightCol + 1 < cols && land[r][rightCol + 1] == 1) {
                    rightCol++;
                }

                result.add(new int[]{r, c, bottomRow, rightCol});
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}