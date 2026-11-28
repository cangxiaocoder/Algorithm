package com.cangxiao.graph;

/**
 * @Author: cangxiao
 * @Since: 27/11/2026
 * @description: 463. 岛屿的周长
 */
public class LandPerimeter {

    public static void main(String[] args) {
        int[][] grid = new int[][]{{0, 1, 0, 0}, {1, 1, 1, 0}, {0, 1, 0, 0}, {1, 1, 0, 0}};
        LandPerimeter landPerimeter = new LandPerimeter();
        System.out.println(landPerimeter.islandPerimeter(grid));
    }

    public int islandPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1){
                    count = dfs(grid, i, m, j, n);
                }
            }
        }
        return count;
    }

    private int dfs(int[][] grid, int i, int m, int j, int n) {
        if (!inArea(i, m, j, n)) {
            // 边界周长 +1
            return 1;
        }
        if (grid[i][j] == 0) {
            // 遇到海洋周长 +1
            return 1;
        }
        if (grid[i][j] != 1) {
            return 0;
        }
        // 已经遍历过的节点
        grid[i][j] = 2;
        // 汇总所有边长
        int a1 = dfs(grid, i + 1, m, j, n);
        int a2 = dfs(grid, i - 1, m, j, n);
        int a3 = dfs(grid, i, m, j + 1, n);
        int a4 = dfs(grid, i, m, j - 1, n);
        return a1 + a2 + a3 + a4;
    }

    private boolean inArea(int i, int m, int j, int n){
        return i >= 0 && i < m && j >= 0 && j < n;
    }
}
