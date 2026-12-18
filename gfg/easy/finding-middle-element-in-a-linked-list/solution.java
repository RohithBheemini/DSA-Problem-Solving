/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    int getMiddle(Node head) {
        // code here
        if(head==null) return -1;
        if(head.next==null) return head.data;
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        int mid= cnt/2;
        temp=head;
        while(temp!=null && mid-->0){
            head=head.next;
        }
        return head.data;
    }
}