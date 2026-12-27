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
    public ListNode deleteMiddle(ListNode head) {
        int cnt=0;
        if(head==null || head.next==null) return null;
        ListNode temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        int k=0;
        temp=head;
        ListNode prev=null;
        while(temp!=null){
            if(k==cnt/2){
                prev.next=temp.next;
            }
            k++;
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}