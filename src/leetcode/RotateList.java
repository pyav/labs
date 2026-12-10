/**
 * https://leetcode.com/problems/rotate-list/description
 *
 * Output:
 * ------
 * 4
 * 5
 * 1
 */

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Arr {
    ListNode head;
    int count;
    Arr(ListNode _head, int _count) {
        this.head = _head;
        this.count = _count;
    }
}

public class RotateList {
    private Arr reverseList(ListNode head) {
        ListNode prev = null;
        ListNode next = null;
        ListNode curr = head;
        int count = 0;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            count++;
        }
        head = prev;
        return new Arr(head, count);
    }

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        
        Arr obj = reverseList(head);
        ListNode newHead = obj.head;
        int count = obj.count;
        int rotations = k % count;

        if (0 == rotations) {
            return reverseList(newHead).head;
        }

        ListNode firstPart = newHead;
        ListNode secondPart = null;
        ListNode curr = newHead;
        ListNode prev = null;

        for (int i = 0; i < rotations; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        firstPart = prev;
        secondPart = curr;
        Arr remaining = reverseList(secondPart);
        ListNode tail = firstPart;

        while (tail.next != null) {
            tail = tail.next;
        }

        tail.next = remaining.head;

        return firstPart;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        ListNode newHead = new RotateList().rotateRight(head, 2);
        System.out.println(newHead.val);
        System.out.println(newHead.next.val);
        System.out.println(newHead.next.next.val);
    }
}

