import java.util.Scanner;

public class reversequestion {
    static class Node{
        int data;
        Node next;
        Node(int data1){
            this.data=data1;
        }

    }
    private static Node reverse(Node head){
        Node prev=null;
        Node curr=head;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }   
        return prev;
    }
    private static Node createlist(Scanner sc,int n){
        Node head=null;
        Node tail=null;
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            Node newNode=new Node(val);
            if(head==null)
            {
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
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of nodes");
        int n=sc.nextInt();
        Node head=createlist(sc,n);
        head=reverse(head);
        Node curr=head;
        while(curr!=null){
            System.out.print(curr.data+(curr.next!=null?"->":""));
            curr=curr.next;
        }
        System.out.println();
        sc.close();

    }
}
