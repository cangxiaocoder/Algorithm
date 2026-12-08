package com.cangxiao.maritx;

import java.util.Arrays;

/**
 * @Author: cangxiao
 * @Since: 8/12/2026
 * @description: 73. 矩阵置零
 */
public class SetZeros {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] zeros = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                zeros[i][j] = matrix[i][j];
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0){
                    setZero(zeros,i,j,m,n);
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = zeros[i][j];
            }
        }
    }

    private void setZero(int[][] zeros, int i, int j, int m, int n){
        for (int k = 0; k < n; k++) {
            zeros[i][k] = 0;
        }
        for (int k = 0; k < m; k++) {
            zeros[k][j] = 0;
        }
    }

    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        SetZeros setZeros = new SetZeros();
        setZeros.setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix));
    }
}
