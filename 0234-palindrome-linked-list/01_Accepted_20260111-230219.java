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
    public boolean isPalindrome(ListNode head) {
        List<Integer> list = new ArrayList<>();
        ListNode curr = head;

        // Step 1: Copy all node values into a list
        while (curr != null) {
            list.add(curr.val);  // val, not value
            curr = curr.next;
        }

        // Step 2: Check palindrome using two pointers
        int left = 0;
        int right = list.size() - 1;
        while (left < right) {
            if (!list.get(left).equals(list.get(right))) {
                return false; // mismatch found
            }
            left++;
            right--;
        }

        return true; // all matched
    }
}
