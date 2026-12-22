# Size of Doubly Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the **head** of a doubly linked list, calculate the total number of nodes present in the list.

 **Examples:** 

```
Input: head = 1 <-> 2 <-> 3 <-> 4

Output: 4
Explanation: The size of the liked list is 4 which is the number of nodes in it
``` ```
Input: head = 1 <-> 2

output: 2
Explanation: The size of the liked list is 2 which is the number of nodes in it. 
```

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T17:54:42.251Z  

```java
/*
class Node {
    int data;
    Node next;
    Node prev;
    Node(int a) {
        data = a;
        next = null;
        prev = null;
    }
} */

class Solution {
    public int findSize(Node head) {
        // Code Here
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/size-of-doubly-linked-list--114556/1)