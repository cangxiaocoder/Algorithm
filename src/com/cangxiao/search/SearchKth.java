package com.cangxiao.search;

import com.cangxiao.common.TreeNode;
import com.cangxiao.structure.tree.BinaryTree;

import java.util.ArrayDeque;
import java.util.LinkedList;

/**
 * @Author: cangxiao
 * @Since: 16/11/2026
 * @description: 230. 二叉搜索树中第 K 小的元素
 */
public class SearchKth {

    int k, res;

    public int kthSmallest2(TreeNode root, int k) {
        this.k = k;
        mid(root);
        return res;
    }

    public void mid(TreeNode node) {
        if (node != null) {
            mid(node.left);
            k--;
            if (k == 0) {
                res = node.val;
            }
            mid(node.right);
        }
    }

    public int kthSmallest3(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            TreeNode tempNode = stack.pop();
            k--;
            if (k == 0) {
                return tempNode.val;
            }
            if (tempNode.right != null) {
                current = tempNode.right;
            }
        }
        return -1;
    }

    public int kthSmallest(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            k--;
            if (k == 0) {
                break;
            }
            current = current.right;
        }
        return current == null ? -1 : current.val;
    }

    public static void main(String[] args) {
        SearchKth searchKth = new SearchKth();
        TreeNode left = new TreeNode(3, new TreeNode(2, new TreeNode(1), null), new TreeNode(4));
        TreeNode right = new TreeNode(6);
        TreeNode root = new TreeNode(5, left, right);
        int i = searchKth.kthSmallest(root, 30);
        System.out.println(i);
    }
}
