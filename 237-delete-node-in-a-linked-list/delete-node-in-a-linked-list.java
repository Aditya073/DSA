/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        ListNode front = node.next;

        while (front != null) {

            node.val = front.val;

            if (front.next == null) {
                node.next = null;
                break;
            }
            node = node.next;
            front = front.next;
        }
    }
}