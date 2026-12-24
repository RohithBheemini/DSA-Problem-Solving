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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int cnt=0;
        if(head==null) return head;
        if(head.next==null) return null;
        ListNode temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        temp=head;
        int k=0;
        ListNode prev=null;
        while(temp!=null){
            k++;
            if(cnt==n){
                head=head.next;
                return head;
            }
            if(cnt-n+1==k){
                prev.next=temp.next;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}