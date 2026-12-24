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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode t1=list1;
        ListNode t2=list2;
        if(t1==null){
            if(t2==null) return null;
            if(t2!=null) return list2;
        }
        if(t2==null && t1!=null) return list1;
        ListNode dummy=new ListNode(-1);
        ListNode curr=dummy;
        while(t1!=null && t2!=null){
            if(t1.val<=t2.val){
                ListNode newNode=new ListNode(t1.val);
                curr.next=newNode;
                curr=curr.next;
                t1=t1.next;
            }
            else{
                ListNode newNode=new ListNode(t2.val);
                curr.next=newNode;
                curr=curr.next;
                t2=t2.next;
            }
        }
        while(t1!=null){
            ListNode newNode=new ListNode(t1.val);
            curr.next=newNode;
            curr=curr.next;
            t1=t1.next;
        }
        while(t2!=null){
            ListNode newNode=new ListNode(t2.val);
            curr.next=newNode;
            curr=curr.next;
            t2=t2.next;
        }
        return dummy.next;
    }
}