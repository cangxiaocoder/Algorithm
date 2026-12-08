package com.cangxiao.linkedlist;

import java.util.*;

import com.cangxiao.common.ListNode;

/**
 * @author cangxiao
 * @since 2026-12-07
 * @description142. 环形链表 II
 */
public class DetectCycle {
    public ListNode detectCycle2(ListNode head) {
        if (head == null) {
            return null;
        }
        Set<ListNode> existSet = new HashSet<>();
        ListNode node = head;
        while (node!= null) {
            if(existSet.contains(node)){
                return node;
            }else{
                existSet.add(node);
            }
            node = node.next;
        }
        return null;

    }

    /**
     * 快慢指针相遇一定是快指针比慢指针多走了 n 圈的环， 慢指针一定没有走完一圈，如果慢指针已经走完一圈，快指针已经走完两圈了，必定早就相遇了
     * 假如起点到环点(不包含环点)的距离为 a， 相遇点距离环点为 b, 相遇点走完剩下的路径到环点的距离为c,
     * 那么存在：fast = a + n(b + c) + b slow = a + b, fast = 2 * slow
     * 即 a + n(b + c) + b = 2(a + b); 则 a = n(b + c) - b;
     * 也就是指针从相遇点开始走n 圈 刚好为起点到环点（不包含环点）的距离 a
     * 而slow指针刚好在相遇点，如果同时让一个新指针从起点走到环点，此时慢指针也刚好到达环点
     * @param head
     * @return
     */
    public ListNode detectCycle(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast!=null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow){
                break;
            }
        }
        // 没有环
        if (fast == null || fast.next == null){
            return null;
        }
        fast = head;
        while (fast != slow) {
            slow = slow.next;
            fast = fast.next;
        }
        return fast;

    }

    public static void main(String[] args) {
        ListNode node4 = new ListNode(-4);
        ListNode node1 = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(0);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node2;
        DetectCycle detectCycle = new DetectCycle();
        System.out.println(detectCycle.detectCycle(node1).val);
    }
}
