package com.cangxiao;

import com.cangxiao.common.ListNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: cangxiao
 * @Since: 25/11/2026
 * @description: 反转链表
 * <p>
 * 链表反转
 * ListNode {
 * int value;
 * ListNode next;
 * }
 * <p>
 * ListNode reverse(ListNode head) {
 * // write your code here
 * }
 */
public class ReverseNode {

    public static void main(String[] args) {

    }

    ListNode reverse(ListNode head) {
        return recur(null, head);

    }

    ListNode recur(ListNode pre, ListNode cur) {
        if (cur == null){
            return pre;
        }
        ListNode result = recur(cur, cur.next);
        cur.next = pre;
        return result;
    }
}
