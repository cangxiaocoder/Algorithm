package com.cangxiao.heap;

/**
 * @Author: cangxiao
 * @Since: 29/11/2026
 * @description: 215. 数组中的第K个最大元素
 */
public class FindKthLargest {

    public int findKthLargest(int[] nums, int k) {
        // num的范围是-10000 <= nums[i] <= 10000， 负数索引用正数代替
        int[] buckets = new int[20001];
        for (int num : nums) {
            buckets[10000 + num]++;
        }
        // 桶排序后从大往小遍历
        for (int i = buckets.length - 1; i >= 0; i--) {
            k = k - buckets[i];
            if (k<=0){
                return i - 10000;
            }
        }
        return 0;
    }
}
