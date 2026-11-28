package com.cangxiao.common;

/**
 * @Author cangxiao
 * @Date 2022/3/26
 * @Desc
 */
public class TreeNode {

    public int val;
    public TreeNode parent;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int x) {
        val = x;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    public TreeNode(int val, TreeNode parent) {
        this.val = val;
        this.parent = parent;
    }
}
