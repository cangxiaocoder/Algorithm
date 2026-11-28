package com.cangxiao.graph;

import java.util.*;

/**
 * @Author: cangxiao
 * @Since: 28/11/2026
 * @description: 207. 课程表
 */
public class Course2 {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indeg = new int[numCourses];
        int length = prerequisites.length;
        for (int i = 0; i < length; i++) {
            int cur = prerequisites[i][0];
            // 记录当前课程的入度，即当前课程依赖的多少个其它课程
            indeg[cur]++;
        }
        System.out.println("indeg = " + Arrays.toString(indeg));
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0){
                // 将入度课程为0的课程加入队列，这些课程不依赖任何其它课程
                queue.offer(i);
            }
        }
        int[] result = new int[numCourses];
        int k = 0;
        while (!queue.isEmpty()){
            Integer poll = queue.poll();
            result[k++] = poll;
            for (int i = 0; i < length; i++) {
                int cur = prerequisites[i][0];
                int pre = prerequisites[i][1];
                // 如果当前课程依赖入度为0 的课程，就将他的入度减去1，如果减去1后依赖的课程为0，说明当前课程已经可修
                if (pre == poll){
                    indeg[cur]--;
                    if (indeg[cur] == 0){
                        queue.offer(cur);
                    }
                }
            }
        }
        if (k != numCourses){
            return new int[0];
        }
        return result;
    }

    public int[] findOrder2(int numCourses, int[][] prerequisites) {
        int[] indeg = new int[numCourses];
        // 存储当前课程修改完后，哪些课程的入度需要减去1
        List<List<Integer>> adjacency  = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int cur = prerequisite[0];
            int pre = prerequisite[1];
            // 记录当前课程的入度，即当前课程依赖的多少个其它课程
            indeg[cur]++;
            adjacency.get(pre).add(cur);
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0){
                // 将入度课程为0的课程加入队列，这些课程不依赖任何其它课程
                queue.offer(i);
            }
        }
        int[] result = new int[numCourses];
        int k = 0;
        while (!queue.isEmpty()){
            Integer poll = queue.poll();
            result[k++] = poll;
            for (Integer i : adjacency.get(poll)) {
                // 如果当前课程依赖入度为0 的课程，就将他的入度减去1，如果减去1后依赖的课程为0，说明当前课程已经可修
                indeg[i]--;
                if (indeg[i] == 0){
                    queue.offer(i);
                }
            }
        }
        if (k != numCourses){
            return new int[0];
        }
        return result;
    }


    public static void main(String[] args) {
//        int[][] p = {{3, 0}, {3, 1}, {4, 1}, {4, 2}, {5, 3}, {5, 4}};
        int[][] p = {{1, 0}, {0, 1}};
//        int[][] p = {{1,4},{2,4},{3,1},{3,2}};
        int[] result = new Course2().findOrder(2, p);
        System.out.println(Arrays.toString(result));
    }
}
