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
    public ListNode partition(ListNode head, int x) {
        if(head==null || head.next==null) return head;
        ListNode temp=head;
        ListNode lowH=new ListNode(-1);
        ListNode low=lowH;
        ListNode highH=new ListNode(-1);
        ListNode high=highH;
        while(temp!=null){
            if(temp.val<x){
                low.next=temp;
                low=low.next;
            }
            else{
                high.next=temp;
                high=high.next;
            }
            temp=temp.next;
        }
        high.next=null;
        low.next=highH.next;
        return lowH.next;
    }
}