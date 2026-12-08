package com.cangxiao.array;

import java.util.Arrays;

import javax.sound.sampled.SourceDataLine;

/**
 * @author cangxiao
 * @since 2026-12-07
 * @description
 */
public class ProductExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        result[0] = 1;
        for (int i = 1; i < nums.length; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        int temp  =1;
        for (int i = nums.length - 2; i >= 0; i--) {
            temp *= nums[i + 1];
            result[i] = result[i] * temp;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,4};
        ProductExceptSelf productExceptSelf = new ProductExceptSelf();
        int[] result = productExceptSelf.productExceptSelf(nums);
        System.out.println(Arrays.toString(result));
    }
}
