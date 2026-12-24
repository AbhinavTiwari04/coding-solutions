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
    public ListNode partition(ListNode head, int x) {
      ListNode s=new ListNode(0);
      ListNode r=new ListNode(x);
      ListNode ans=s,join=r;
      for(ListNode t=head;t!=null;t=t.next){
        if(t.val<x){
            s.next=new ListNode(t.val);
            s=s.next;
        }else{
            r.next=new ListNode(t.val);
            r=r.next;
        }
      }
     s.next=join.next;
    //  System.out.println(s.val);
    //  for(ListNode temp=s;)
     return ans.next;

    }
}