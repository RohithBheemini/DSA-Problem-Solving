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
    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null) return true;
        ListNode temp=head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        temp=head;
        int i=0;
        int[] arr=new int[cnt];
        while(temp!=null && i<cnt){
            arr[i]=temp.val;
            temp=temp.next;
            i++;
        }
        int l=0;
        int r=cnt-1;
        while(l<r){
            if(arr[l]!=arr[r]) return false;
            l++;r--;
        }
        return true;
        
    }
}