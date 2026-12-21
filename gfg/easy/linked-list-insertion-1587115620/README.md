# Linked List End Insertion

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the **head** of a Singly Linked List and a value **x**, insert that value **x** at the end of the LinkedList and return the **head** of the modified Linked List.

 **Examples :** 

```
Input: x = 6,
   

Output: 1 -> 2 -> 3 -> 4 -> 5 -> 6
Explanation: We can see that 6 is inserted at the end of the linkedlist.
   

``` ```
Input: x = 1,
   

Output: 4 -> 5 -> 1
Explanation: We can see that 1 is inserted at the end of the linked list.
      

```

## Solution

**Language:** Java  
**Runtime:** 2.19 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T16:13:12.192Z  

```java
/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node insertAtEnd(Node head, int x) {
        // code here
        if(head==null) return new Node(x);
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        Node newNode=new Node(x);
        temp.next=newNode;
        return head;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/linked-list-insertion-1587115620/1)