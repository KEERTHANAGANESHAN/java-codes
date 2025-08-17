class node{
    int data;
    node next;
    node(int data){
        this.data=data;
        this.next=null;
    }
}
class LinkedList{
    node head,tail;
    void insertAtPos(int pos,int num){
        node front=head,back;
        node newNode=new node(num);
        for(int i=0;i<pos-1;i++){
            front=front.next;
        }
        back=front.next;
        front.next=newNode;
        newNode.next=back;
    }
    void insertAtLast(int num){
        node newNode=new node(num);
        if(head==null){
            head=newNode;
            tail=newNode;
        }
        else{
            tail.next=newNode;
            tail=newNode;
        }
    }
    void insertAtBeg(int num){
        node newNode=new node(num);
        if(head==null){
            head=newNode;
            tail=newNode;
        }
        else{
           newNode.next=head;
            head=newNode;
        }
    }
    void deleteFirst(){
        head=head.next;
    }
    void deleteLast(){
        node temp=head;
        if(temp.next==null){
            head=null;
            tail=null;
            return;        
        }
        while(temp.next.next!=null){
            temp=temp.next;
        }
            tail=temp;
            tail.next=null;
        
    }
    void deleteAtmid(int num){
        node temp=head;
        if(head.data==num){
            head=head.next;
            return;
        }
        while(temp.next.data!=num){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    void display(){
        if (head==null)return;
        node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
}
public class Main
{
	public static void main(String[] args) {
	LinkedList ll=new LinkedList();
	ll.insertAtLast(4);
	ll.insertAtLast(89);
	ll.insertAtLast(56);
	ll.insertAtLast(12);
	ll.insertAtBeg(1);
	ll.insertAtBeg(2);
	ll.insertAtPos(3,100);
	ll.deleteFirst();
	ll.deleteLast();
	ll.deleteAtmid(56);
	ll.display();
	}
}
