package com.cangxiao.heap;

import java.util.*;

/**
 * @Author: cangxiao
 * @Since: 29/11/2026
 * @description: 215. 数组中的第K个最大元素
 */
public class KthSmallestPairs {

    public List<List<Integer>> kSmallestPairs2(int[] nums1, int[] nums2, int k) {
        PriorityQueue<Pair> pairs = new PriorityQueue<>(k, Comparator.comparingInt(p -> p.value));
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                Pair pair = new Pair(i, j, nums1[i] + nums2[j]);
                pairs.offer(pair);
            }
        }
        List<List<Integer>> result = new ArrayList<>();
        while (--k >= 0 && !pairs.isEmpty()) {
            Pair poll = pairs.poll();
            result.add(List.of(nums1[poll.i], nums2[poll.j]));
        }
        return result;
    }


    /**
     * 	    j=1	j=3	j=5
     * i=0	1	3	5
     * i=1	2	4	6
     * i=2	3	5	7
     * 先将每行的队头放入最小队中， i=0 j =0 时一定最小，然后坐标向右移动入队，然后再去最小堆堆顶元素
     * 如：先加 1 2 3 入堆，然后取堆顶的最小值1，再向右移动，3入堆.此时最小时 i=1 j=1 的2，
     * 然后取出2 向右移动4入堆，此时最小值是 i=2 j=1 的3 （队列先入先出，这个值先入堆）
     * 然后取3，向右移动 5入堆，此时最小值是 i=0 j= 3 的3
     * @param nums1
     * @param nums2
     * @param k
     * @return
     */
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<Pair> pairs = new PriorityQueue<>(k, Comparator.comparingInt(p -> p.value));
        for (int i = 0; i < nums1.length; i++) {
            Pair pair = new Pair(i, 0, nums1[i] + nums2[0]);
            pairs.offer(pair);
        }
        List<List<Integer>> result = new ArrayList<>();
        while (--k >= 0 && !pairs.isEmpty()) {
            Pair poll = pairs.poll();
            result.add(List.of(nums1[poll.i], nums2[poll.j]));
            if (poll.j + 1 < nums2.length) {
                pairs.offer(new Pair(poll.i, poll.j + 1, nums1[poll.i] + nums2[poll.j + 1]));
            }
        }
        return result;
    }

    private static class Pair {
        int i;
        int j;
        int value;

        Pair(int i, int j, int value) {
            this.i = i;
            this.j = j;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{0, 0, 0, 0, 0};
        int[] nums2 = new int[]{-3, 22, 35, 56, 76};
        int k = 22;
        KthSmallestPairs kthSmallestPairs = new KthSmallestPairs();
        System.out.println(kthSmallestPairs.kSmallestPairs(nums1, nums2, k));
    }
}
