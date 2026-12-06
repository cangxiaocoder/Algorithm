package com.cangxiao.array;

import java.util.HashMap;
import java.util.Map;

/**
 * @author cangxiao
 * @since 2026-12-06
 * @description
 */
public class SumKSubArray {

    public int subarraySum2(int[] nums, int k) {
        int length = nums.length;
        if (length < 1) {
            return 0;
        }
        int count = 0;
        for (int start = 0; start < length; start++) {
            int sum = 0;
            for (int end = start; end >= 0; end--) {
                sum += nums[end];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    public int subarraySum(int[] nums, int k) {
        int length = nums.length;
        if (length < 1) {
            return 0;
        }
        int count = 0;
        // 记录前缀和
        Map<Integer, Integer> map = new HashMap<>();
        int preSum = 0;
        map.put(preSum, 1);
        for (int i = 0; i < length; i++) {
            preSum += nums[i];
            if (map.containsKey(preSum - k)) {
                count += map.get(preSum - k);
            }
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        SumKSubArray sumKSubArray = new SumKSubArray();
        // int[] nums = new int[]{1, 2, 3};
        // int[] nums = new int[]{1};
        int[] nums = new int[] { 1, -1, 0 };
        // int[] nums = new int[]{1, 0, 0 ,2, 0, 3};
        int k = 0;
        System.out.println(sumKSubArray.subarraySum(nums, k));
    }

}
