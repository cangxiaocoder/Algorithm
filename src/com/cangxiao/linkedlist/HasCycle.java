package com.cangxiao.linkedlist;

import com.cangxiao.common.ListNode;

/**
 * @author cangxiao
 * @description
 * @since 2026-12-07
 */
public class HasCycle {
    public boolean hasCycle(ListNode head) {
        if (head == null) {
            return false;
        }
        ListNode slow = head;
        ListNode fast = head.next;
        while (slow != fast && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return fast != null && fast.next != null;
    }
}
