# Convert Binary Number in a Linked List to Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given `head` which is a reference node to a singly-linked list. The value of each node in the linked list is either `0` or `1`. The linked list holds the binary representation of a number.

Return the *decimal value* of the number in the linked list.

The **most significant bit** is at the head of the linked list.

 

 **Example 1:** 

```
Input: head = [1,0,1]
Output: 5
Explanation: (101) in base 2 = (5) in base 10

```

 **Example 2:** 

```
Input: head = [0]
Output: 0

```

 

 **Constraints:** 

- The Linked List is not empty.
- Number of nodes will not exceed `30`.
- Each node's value is either `0` or `1`.

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.6 MB  
**Submitted:** 2026-12-21T17:30:32.572Z  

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
    public int getDecimalValue(ListNode head) {
        long num=0;
        ListNode temp=head;
        if(head==null) return 0;
        if(head.next==null) return head.val;
        while(temp!=null){
            num=num*10+temp.val;
            temp=temp.next;
        }
        long k=2;
        long n=num%10;
        long dec=0;
        if(n==1) dec+=1;
        num/=10;
        while(num>0){
            n=num%10;
            dec+=n*k;
            num/=10;
            k*=2;
        }
        return (int)dec;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/)