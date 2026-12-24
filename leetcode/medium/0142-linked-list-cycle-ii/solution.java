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
        ListNode slow=head, fast=null;
        if(head.next!=null && head.next.next!=null)
        fast=head.next.next;

        while(fast!=null && fast.next!=null&& fast.next.next!=null){
          if(slow==fast)return slow;
          slow=slow.next;
          fast=fast.next.next;
        }
        return null;
    }
}