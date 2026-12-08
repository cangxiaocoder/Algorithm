package com.cangxiao.array;

import java.util.HashSet;
import java.util.Set;

/**
 * @Author: cangxiao
 * @Since: 8/12/2026
 * @description: 41. 缺失的第一个正数
 */
public class FirstMissingPositive {

    public int firstMissingPositive2(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int i = 1; i <= nums.length; i++) {
            if (!set.contains(i)){
                return i;
            }
        }
        return nums.length + 1;
    }

    /**
     * 原地哈希，让对应的数放到对应的下标上，
     * 要找的数一定再 [1, N+1]的位置
     * @param nums
     * @return
     */
    public int firstMissingPositive(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < nums.length; i++) {
            // nums[i] == nums[nums[i] - 1] 说明当前数正好再对应的索引位置上，比如 4的索引为3，3的索引为2，则不需要交换位置
            while (nums[i]>=1 && nums[i]<=len &&  nums[i] != nums[nums[i] - 1]){
                swap(nums, i, nums[i] - 1);
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (i != nums[i] - 1){
                return i + 1;
            }
        }
        return len + 1;
    }

    private  void  swap(int[] nums, int index1, int index2){
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }
}
