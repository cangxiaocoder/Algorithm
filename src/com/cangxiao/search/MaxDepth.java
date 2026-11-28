package com.cangxiao.search;

import com.cangxiao.common.TreeNode;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * @Author: cangxiao
 * @Since: 23/11/2026
 * @description: 104.二叉树的最大深度
 */
public class MaxDepth {

    public static void main(String[] args) {
        TreeNode left = new TreeNode(2, new TreeNode(1, new TreeNode(5), new TreeNode(1)));
        TreeNode right = new TreeNode(4, new TreeNode(3, null, new TreeNode(6)), new TreeNode(-1, null, new TreeNode(8)));
        TreeNode root = new TreeNode(0, left, right);
        int dept = new MaxDepth().maxDept(root);
        System.out.println(dept);

    }

    public int maxDept(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(maxDept(root.left), maxDept(root.right)) + 1;
    }

    public int maxDept2(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        int dept = 0;
        if (root == null) {
            return dept;
        }
        queue.offer(root);
        while (!queue.isEmpty()) {
            dept++;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode poll = queue.poll();
                if (poll.left != null) {
                    queue.offer(poll.left);
                }
                if (poll.right != null) {
                    queue.offer(poll.right);
                }
            }
        }
        return dept;
    }
}
