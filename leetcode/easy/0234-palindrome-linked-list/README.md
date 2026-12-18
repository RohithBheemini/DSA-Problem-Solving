# Palindrome Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the `head` of a singly linked list, return `true` *if it is a **palindrome** or* `false` *otherwise*.

 

 **Example 1:** 

```
Input: head = [1,2,2,1]
Output: true

```

 **Example 2:** 

```
Input: head = [1,2]
Output: false

```

 

 **Constraints:** 

- The number of nodes in the list is in the range `[1, 105]`.
- `0 <= Node.val <= 9`

 

 **Follow up:** Could you do it in `O(n)` time and `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 73.79%)  
**Memory:** 94.7 MB (beats 34.01%)  
**Submitted:** 2026-12-18T16:41:10.803Z  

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
    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null) return true;
        ListNode temp=head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        temp=head;
        int i=0;
        int[] arr=new int[cnt];
        while(temp!=null && i<cnt){
            arr[i]=temp.val;
            temp=temp.next;
            i++;
        }
        int l=0;
        int r=cnt-1;
        while(l<r){
            if(arr[l]!=arr[r]) return false;
            l++;r--;
        }
        return true;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-linked-list/)