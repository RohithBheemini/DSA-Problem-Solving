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
    public int getDecimalValue(ListNode head) {
        long num=0;
        ListNode temp=head;
        if(head==null) return 0;
        if(head.next==null) return head.val;
        while(temp!=null){
            num=num*10+temp.val;
            temp=temp.next;
        }
        long k=2;
        long n=num%10;
        long dec=0;
        if(n==1) dec+=1;
        num/=10;
        while(num>0){
            n=num%10;
            dec+=n*k;
            num/=10;
            k*=2;
        }
        return (int)dec;
    }
}