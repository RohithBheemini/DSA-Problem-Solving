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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;
        if(k==0) return head;
        ListNode temp=head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        temp=head;
        ListNode newHead=new ListNode(-1);
        ListNode before=newHead;
        ListNode secondH=new ListNode(-1);
        ListNode after=secondH;
        k%=cnt;
        int a=cnt-k;
        if(cnt==k) return head;
        while(temp!=null){
            if(a>0){
                after.next=temp;
                after=after.next;
                a--;
            }
            else{
                before.next=temp;
                before=before.next;
            }
            temp=temp.next;
        }
        after.next=null;
        before.next=secondH.next;
        return newHead.next;
    }
}