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
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null || head.next.next == null) return head;

        ListNode odd = head;
        ListNode even = head.next;
        ListNode dummyEvenHead = even;

        while(even != null && even.next != null){
            odd.next = even.next;
            odd = odd.next; // update the odd pointer

            even.next = odd.next;
            even = even.next; // update the even pointer
        }

        odd.next = dummyEvenHead;
        return head;
    }
}