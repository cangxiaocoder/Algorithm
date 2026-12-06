package com.cangxiao.twoPointers;

/**
 * @author cangxiao
 * @since 2026-12-02
 * @description 11. 盛最多水的容器
 */
public class MaxArea {

    public int maxArea(int[] height) {
        if (height.length < 2) {
            return 0;
        }
        if (height.length == 2) {
            return Math.min(height[0], height[1]);
        }
        int i = 0, j = height.length - 1;
        int maxArea = 0;
        while (i < j) {
            int area = (j - i) * Math.min(height[i], height[j]);
            maxArea = Math.max(maxArea, area);
            if (height[i] < height[j]) {
                i ++;
            }else{
                j--;
            }
        }
        return maxArea;

    }


    public static void main(String[] args) {
//        int[] height = new int[]{1,8,6,2,5,4,8,3,7};
//        int[] height = new int[]{1,2,3,1000,9};
        int[] height = new int[]{2,3,4,5,18,17,6};
        MaxArea maxArea = new MaxArea();
        System.out.println(maxArea.maxArea(height));
    }
}
