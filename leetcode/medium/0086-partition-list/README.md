# Partition List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list and a value `x`, partition it such that all nodes **less than** `x` come before nodes **greater than or equal** to `x`.

You should **preserve** the original relative order of the nodes in each of the two partitions.

 

 **Example 1:** 

```
Input: head = [1,4,3,2,5,2], x = 3
Output: [1,2,2,4,3,5]

```

 **Example 2:** 

```
Input: head = [2,1], x = 2
Output: [1,2]

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[0, 200]`.
- `-100 <= Node.val <= 100`
- `-200 <= x <= 200`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.6 MB (beats 5.17%)  
**Submitted:** 2026-12-24T10:56:46.996Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/partition-list/)