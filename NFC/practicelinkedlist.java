import java.util.*;
public class practicelinkedlist {
    static class Node{
        int val;
        Node next;
        Node(int val1){
            this.val=val1;
        }
    }
    private static Node createlist(Scanner sc, int n){
        Node head=null;
        Node tail=null;
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            Node node=new Node(val);
            if(head==null){
                head=node;
                tail=node;
            }
            else{
                tail.next=node;
                tail=node;
            }
        }
        return head;
        
    }
    private static Node reverselist(Node head){
        if(head==null)
            return null;
        Node prev=null;
        Node curr=head;
        while(curr!=null){
            Node temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        return prev;
    }
    private static 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Node head=createlist(sc,n);
        Node reverse=reverselist(head);
        while(reverse!=null){
            System.out.print(reverse.val+" ");
        }
    }
}
