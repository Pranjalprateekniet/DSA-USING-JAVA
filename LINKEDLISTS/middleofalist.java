import java.util.*;
public class middleofalist {
    static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val=val;
        }
    }
    private static ListNode createlist(Scanner sc,int n){
        ListNode head=null;
        ListNode tail=null;
        for(int i=0;i<n;i++){
            int data=sc.nextInt();
            ListNode newNode=new ListNode(data);
            if(head==null){
                head=newNode;
                tail=newNode;
            }
            else{
                tail.next=newNode;
                tail=newNode;
            }

        }
        return head;
    }
    private static ListNode middle(ListNode head){
        ListNode temp=head;
        ListNode fast=head;
        ListNode slow=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of nodes");
        int n=sc.nextInt();
        ListNode head=createlist(sc,n);
        head=middle(head);
        ListNode curr=head;
        System.out.println("Middle of the linked list="+(curr.val));
    }
}
