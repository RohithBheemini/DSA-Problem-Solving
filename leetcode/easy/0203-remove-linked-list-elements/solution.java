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
    public ListNode removeElements(ListNode head, int val) {
        if(head==null) return head;
        if(head.next==null){
            if(head.val==val) return null;
            else return head;
        }
        ListNode temp=head;
        ListNode prev=temp;
        while(temp!=null){
            if(head.val==val){
                head=head.next;
                temp=temp.next;
                prev=prev.next;
                continue;
            }
            if(temp.val==val){
                prev.next=temp.next;
                temp=temp.next;
            }
            else{
                prev=temp;
                temp=temp.next;
            }
        }
        return head;
    }
}