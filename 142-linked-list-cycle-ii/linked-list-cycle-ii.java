/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                // cycle is detected, find its origin
                ListNode newPrt = head;

                while (newPrt != slow) {
                    newPrt = newPrt.next;
                    slow = slow.next;
                }
                return slow;
            }
        }

        return null;
    }
}

/*

  ListNode prt = head;

        if(prt == null) return null;
        HashSet map = new HashSet<ListNode>();

        while(prt.next != null){
            if(map.contains(prt)){
                return prt;
            }

            map.add(prt);
            prt = prt.next;
        }

        return null;
 
*/