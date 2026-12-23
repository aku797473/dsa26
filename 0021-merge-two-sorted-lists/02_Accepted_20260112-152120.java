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
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null) return l2;  // if first list is empty, return second
        if (l2 == null) return l1;  // if second list is empty, return first

        if (l1.val < l2.val) {
            l1.next = mergeTwoLists(l1.next, l2);  // merge rest and attach
            return l1;  // return new head
        } else {
            l2.next = mergeTwoLists(l1, l2.next);
            return l2;
        }
    }
}
