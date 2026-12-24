# Merge Two Sorted Lists

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one **sorted** list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return *the head of the merged linked list*.

 

 **Example 1:** 

```
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]

```

 **Example 2:** 

```
Input: list1 = [], list2 = []
Output: []

```

 **Example 3:** 

```
Input: list1 = [], list2 = [0]
Output: [0]

```

 

 **Constraints:** 

- The number of nodes in both lists is in the range `[0, 50]`.
- `-100 <= Node.val <= 100`
- Both `list1` and `list2` are sorted in **non-decreasing** order.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 44 MB (beats 18.53%)  
**Submitted:** 2026-12-24T15:40:36.428Z  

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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode t1=list1;
        ListNode t2=list2;
        if(t1==null){
            if(t2==null) return null;
            if(t2!=null) return list2;
        }
        if(t2==null && t1!=null) return list1;
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        while(t1!=null && t2!=null){
            if(t1.val<=t2.val){
                ListNode newNode=new ListNode(t1.val);
                curr.next=newNode;
                curr=curr.next;
                t1=t1.next;
            }
            else{
                ListNode newNode=new ListNode(t2.val);
                curr.next=newNode;
                curr=curr.next;
                t2=t2.next;
            }
        }
        while(t1!=null){
            ListNode newNode=new ListNode(t1.val);
            curr.next=newNode;
            curr=curr.next;
            t1=t1.next;
        }
        while(t2!=null){
            ListNode newNode=new ListNode(t2.val);
            curr.next=newNode;
            curr=curr.next;
            t2=t2.next;
        }
        return dummy.next;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/merge-two-sorted-lists/)