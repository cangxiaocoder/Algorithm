package com.cangxiao.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @Author: cangxiao
 * @Since: 15/11/2026
 * @description: 56. 合并区间
 */
public class MergeInterval {

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(o -> o[0]));
        List<int[]> list = new ArrayList<>();
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            if (list.isEmpty() || list.getLast()[1] < l){
                list.add(new int[]{l,r});
            }else {
                list.getLast()[1] = Math.max(list.getLast()[1], r);
            }
        }
        return list.toArray(new int[list.size()][2]);
    }

    public static void main(String[] args) {

    }
}
