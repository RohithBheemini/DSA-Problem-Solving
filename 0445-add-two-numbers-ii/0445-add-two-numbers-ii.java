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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1==null) return l2;
        if(l2==null) return l1;
        if(l1.next==null && l1.val==0) return l2;
        if(l2.next==null && l2.val==0) return l1;
        ListNode prev=null;
        ListNode temp=l1;
        ListNode front=null;
        while(temp!=null){
            front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        l1=prev;
        prev=null;
        front=null;
        temp=l2;
        while(temp!=null){
            front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        l2=prev;
        int carry=0;
        ListNode t1=l1;
        ListNode t2=l2;
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        while(t1!=null || t2!=null){
            int sum=carry;
            if(t1!=null) sum+=t1.val;
            if(t2!=null) sum+=t2.val;
            ListNode newNode=new ListNode(sum%10);
            carry=sum/10;
            curr.next=newNode;
            curr=curr.next;
            if(t1!=null) t1=t1.next;
            if(t2!=null) t2=t2.next; 
        }
        if(carry!=0){
            ListNode newNode=new ListNode(carry);
            curr.next=newNode;
            curr=curr.next;
        }
        prev=null;
        front=null;
        temp=dummy.next;
        while(temp!=null){
            front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;
    }
}