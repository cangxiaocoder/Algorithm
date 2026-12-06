package com.cangxiao.array;

/**
 * @Author: cangxiao
 * @Since: 30/11/2026
 * @description: 53. 最大子数组和
 */
public class MaxSubArray {

    public int maxSubArray(int[] nums) {
        int preSub = 0;
        int max = nums[0];
        for (int num : nums) {
            preSub = Math.max(preSub + num, num);
            max = Math.max(preSub, max);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
    }
}
