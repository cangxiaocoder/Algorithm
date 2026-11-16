package com.cangxiao.array;

import com.cangxiao.linkedlist.PartitionList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @Author: cangxiao
 * @Since: 15/11/2026
 * @description: 452. 用最少数量的箭引爆气球
 */
public class PopBalloon {

    public int findMinArrowShots2(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt(o -> o[0]));
        List<int[]> list = new ArrayList<>();
        for (int[] interval : points) {
            int l = interval[0];
            int r = interval[1];
            if (list.isEmpty() || list.getLast()[1] < l){
                list.add(new int[]{l,r});
            }else {
                list.getLast()[0] = Math.max(list.getLast()[0], l);
                list.getLast()[1] = Math.min(list.getLast()[1], r);
            }
        }
        System.out.println(list);
        return list.size();
    }

    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt(o -> o[0]));
        int count = 1;
        // 左端点已排序，仅维护右端点
        int curEnd = points[0][1];
        for (int[] interval : points) {
            int l = interval[0];
            int r = interval[1];
            if (curEnd  < l ){
                count++;
                curEnd = r;
            }else {
                curEnd = Math.min(curEnd, r);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] points = new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        PopBalloon popBalloon = new PopBalloon();
        System.out.println(popBalloon.findMinArrowShots(points));
    }
}
