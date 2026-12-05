/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        ListNode mid = middleElement(head);
        ListNode secondHalf = mid.next;
        mid.next = null;
        ListNode reverseSecond = reverse(secondHalf);

        ListNode first = head;
        ListNode second = reverseSecond;

        while ( second != null ) {
            ListNode temp1 = first.next;
            ListNode temp2 = second.next;
            first.next = second;
            second.next = temp1;
            first = temp1;
            second = temp2;
        }
   
    }

    ListNode middleElement( ListNode head ) {
        ListNode slow = head;
        ListNode fast = head.next;
        while ( fast != null && fast.next != null ) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    ListNode reverse( ListNode head ) {
        ListNode prev = null;
        ListNode current = head;

        while ( current != null ) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

}
