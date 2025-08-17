class node{
    int data;
    node next;
    node pre;
    node(int data){
        this.pre=null;
        this.data=data;
        this.next=null;
    }
}
class LinkedList{
    node head,tail;
    void insertAtLast(int num){
    node newNode=new node(num);
    if(head==null){
        head=newNode;
        tail=newNode;
    }
    else{
        tail.next=newNode;
        newNode.pre=tail;
        tail=newNode;
    }
    tail.next=head;
    head.pre=tail;
    }
    void display(){
        node temp=tail;
        do{
            System.out.print(temp.data+" ");
            temp=temp.pre;
        }while(temp!=tail);
    }
    
}
public class Main
{
	public static void main(String[] args) {
	    LinkedList ll=new LinkedList();
	    ll.insertAtLast(2);
	    ll.insertAtLast(45);
	    ll.insertAtLast(67);
	    ll.insertAtLast(89);
	    ll.display();
	}
}
