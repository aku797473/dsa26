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
    public ListNode removeElements(ListNode head, int val) {
        // Dummy node to handle deletion of head
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        ListNode current = dummy;

        while (current.next != null) {
            if (current.next.val == val) {
                // Skip the node with matching value
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        
        return dummy.next; // New head
    }
}
