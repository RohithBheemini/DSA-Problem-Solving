# Rotate List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list, rotate the list to the right by `k` places.

 

 **Example 1:** 

```
Input: head = [1,2,3,4,5], k = 2
Output: [4,5,1,2,3]

```

 **Example 2:** 

```
Input: head = [0,1,2], k = 4
Output: [2,0,1]

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[0, 500]`.
- `-100 <= Node.val <= 100`
- `0 <= k <= 2 * 109`

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 21.20%)  
**Memory:** 44.2 MB (beats 9.75%)  
**Submitted:** 2026-12-31T17:49:29.108Z  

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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;
        if(k==0) return head;
        ListNode temp=head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        temp=head;
        ListNode newHead=new ListNode(-1);
        ListNode before=newHead;
        ListNode secondH=new ListNode(-1);
        ListNode after=secondH;
        k%=cnt;
        int a=cnt-k;
        if(cnt==k) return head;
        while(temp!=null){
            if(a>0){
                after.next=temp;
                after=after.next;
                a--;
            }
            else{
                before.next=temp;
                before=before.next;
            }
            temp=temp.next;
        }
        after.next=null;
        before.next=secondH.next;
        return newHead.next;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/rotate-list/)