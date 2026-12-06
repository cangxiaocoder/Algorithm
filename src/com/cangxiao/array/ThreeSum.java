package com.cangxiao.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.lang.model.element.Element;

/**
 * @author cangxiao
 * @since 2026-12-02
 * @description 15. 三数之和
 */
public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int length = nums.length;
        if (length < 3) {
            return result;
        }
        Arrays.sort(nums);
        for (int i = 0; i < length - 2; i++) {
            int point = nums[i];
            if (point > 0) {
                return result;
            }
            // 与前面已经使用过的重复直接跳过
            if (i !=0 && point == nums[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k = length - 1;
            while (j < k) {
                int count = nums[i] + nums[j] + nums[k];
                if (count > 0) {
                    while (j < k && nums[k] == nums[--k]) {
                    }
                } else if (count < 0) {
                    while (j < k && nums[j] == nums[++j]) {
                    }
                } else {
                    result.add(List.of(nums[i], nums[j], nums[k]));
                    while (j < k && nums[k] == nums[--k]) {
                    }
                    while (j < k && nums[j] == nums[++j]) {
                    }
                }
            }

        }
        return result;
    }

    public static void main(String[] args) {
        ThreeSum threeSum = new ThreeSum();
//        int[] nums = {-1,0,1,2,-1,-4};
        int[] nums = {-100,-70,-60,110,120,130,160};
        List<List<Integer>> result = threeSum.threeSum(nums);
        System.out.println("result = " + result);
    }
}
