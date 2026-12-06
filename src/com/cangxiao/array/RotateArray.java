package com.cangxiao.array;

import java.awt.RadialGradientPaint;
import java.util.Arrays;

import javax.print.attribute.standard.NumberOfDocuments;

/**
 * @Author cangxiao
 * @Date 2026/12/06
 * @Desc 189. 轮转数组
 */
public class RotateArray {

    public void rotate2(int[] nums, int k) {
        int length = nums.length;
        int[] result = new int[length];
        for (int i = 0; i < length; i++) {
            result[(i + k) % length] = nums[i];
        }
        for (int i = 0; i < length; i++) {
            nums[i] = result[i];
        }
    }

    public void rotate(int[] nums, int k) {
        int length = nums.length;
        if (k % length == 0) {
            return;
        }
        k = k % length;
        int current = 0;
        int count = 0;
        for (int i = 0; count < length; i++) {
            current = i;
            int prev = nums[i];
            do {
                int next = (current + k) % length;
                int temp = nums[next];
                nums[next] = prev;
                prev = temp;
                current = next;
                count++;
            } while (current != i);
            System.out.println("===="+i);
        }
    }

    public static void main(String[] args) {
//         int[] nums = { 1, 2, 3, 4, 5, 6, 7 };
        int[] nums = { -1, -100, 3, 99,1, 2, 3, 4, 5, 6};
        RotateArray rotateArray = new RotateArray();
        rotateArray.rotate(nums, 3);
        System.out.println(Arrays.toString(nums));
    }

}
