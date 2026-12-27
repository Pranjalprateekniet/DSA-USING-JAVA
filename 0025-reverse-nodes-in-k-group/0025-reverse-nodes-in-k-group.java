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
    private static ListNode reverse(ListNode head,int n){
        ListNode prev=null;
        ListNode curr=head;
        while(n-->0 && curr!=null){
            ListNode temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;

    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || k<=1)
            return head;
        ListNode temp=head;
        int c=0;
        while(temp!=null){
            c++;
            temp=temp.next;
        }
        ListNode dummy=new ListNode(0,head);
        ListNode prevtail=dummy;
        temp=head;

        int nog=c/k;
        while(nog-->0){
            ListNode grouptail=temp;
            ListNode nexthead=temp;
            for(int i=0;i<k && nexthead!=null;i++){
                nexthead=nexthead.next;
            }
            ListNode newhead=reverse(temp,k);
            prevtail.next=newhead;
            grouptail.next=nexthead;
            prevtail=grouptail;
            temp=nexthead;
            
        }
        return dummy.next;
    }
}