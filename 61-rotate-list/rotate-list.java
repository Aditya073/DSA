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
    public ListNode rotateRight(ListNode head, int k) {
        if (k == 0 || head == null || head.next == null)
            return head;
        int size = 0;
        ListNode dHead = head;

        while (dHead != null) {
            dHead = dHead.next;
            size++;
        }
        if (k == size || k % size == 0)
            return head;
        if (k > size) {
            k = k % size;
        }

        // main rotation logic      
        while (k > 0) {
            dHead = head;

            while (dHead.next.next != null) {
                dHead = dHead.next;
            }

            ListNode lastNode = dHead.next;
            dHead.next = null;

            lastNode.next = head;
            head = lastNode;
            
            k--;
        }

        return head;

    }
}