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
        tail.next=head;
    }
    void display(){
        node temp=head;
        do{
            System.out.print(temp.data+" ");
            temp=temp.next;
        } while(temp!=head);
    }
}
public class Main
{
	public static void main(String[] args) {
	 LinkedList ll=new LinkedList();
	 ll.insertAtLast(34);
	 ll.insertAtLast(76);
	 ll.insertAtLast(89);
	 ll.insertAtLast(54);
	 ll.display();
	}
}
