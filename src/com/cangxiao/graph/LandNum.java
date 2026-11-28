package com.cangxiao.graph;

/**
 * @Author: cangxiao
 * @Since: 23/11/2026
 * @description: 200. 岛屿数量
 */
public class LandNum {

    public static void main(String[] args) {
        char[][] grid = new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };
        LandNum landNum = new LandNum();
        System.out.println(landNum.numIslands(grid));
    }


        public int numIslands ( char[][] grid){
            int res = 0;
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[0].length; c++) {
                    if (grid[r][c] == '1') {
                        area(grid, r, c);
                        res++;
                    }
                }
            }
            return res;

        }

        void area ( char[][] grid, int m, int n){
            if (!inArea(grid, m, n)) {
                return;
            }
            if (grid[m][n] != '1') {
                return;
            }
            grid[m][n] = '2';

            area(grid, m + 1, n);
            area(grid, m - 1, n);
            area(grid, m, n + 1);
            area(grid, m, n - 1);
        }

        boolean inArea ( char[][] grid, int r, int c){
            return 0 <= r && r < grid.length
                    && 0 <= c && c < grid[0].length;
        }


        private void dfs ( char[][] grid, int m, int n){
            if (m < 0 || n < 0 || m >= grid.length || n >= grid[0].length) return;
            if (grid[m][n] == '0' || grid[m][n] == '2') {
                return;
            }
            grid[m][n] = '2';

            dfs(grid, m + 1, n);
            dfs(grid, m - 1, n);
            dfs(grid, m, n + 1);
            dfs(grid, m, n - 1);
        }

        private void dfs2 ( char[][] grid, int m, int n){
            if (m < 0 || n < 0 || m >= grid.length || n >= grid[0].length || grid[m][n] == '0') return;

            grid[m][n] = 0;

            dfs(grid, m + 1, n);
            dfs(grid, m - 1, n);
            dfs(grid, m, n + 1);
            dfs(grid, m, n - 1);
        }


    }
