#include <stdlib.h>
static inline int min3(int a, int b, int c) {
    int m = a < b ? a : b;
    return m < c ? m : c;
}
int countPyramids(int** grid, int gridSize, int* gridColSize) {
    int m = gridSize, n = gridColSize[0], ans = 0;
    if (m < 2 || n < 3) return 0;

    int *prev = malloc(n * sizeof(int)), *curr = malloc(n * sizeof(int)), *tmp;

    for (int j = 0; j < n; j++) prev[j] = grid[m - 1][j];
    for (int i = m - 2; i >= 0; i--) {
        curr[0] = grid[i][0];
        curr[n - 1] = grid[i][n - 1];
        for (int j = 1; j < n - 1; j++) {
            curr[j] = grid[i][j] ? 1 + min3(prev[j - 1], prev[j], prev[j + 1]) : 0;
            if (curr[j] > 1) ans += curr[j] - 1;
        }
        tmp = prev; prev = curr; curr = tmp;
    }

    for (int j = 0; j < n; j++) prev[j] = grid[0][j];
    for (int i = 1; i < m; i++) {
        curr[0] = grid[i][0];
        curr[n - 1] = grid[i][n - 1];
        for (int j = 1; j < n - 1; j++) {
            curr[j] = grid[i][j] ? 1 + min3(prev[j - 1], prev[j], prev[j + 1]) : 0;
            if (curr[j] > 1) ans += curr[j] - 1;
        }
        tmp = prev; prev = curr; curr = tmp;
    }

    free(prev);
    free(curr);
    return ans;
}
