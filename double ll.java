class node{
    node pre;
    int data;
    node next;
    node(int data){
        this.pre=null;
        this.data=data;
        this.next=null;
    }
}
class LinkedList{
    node head,tail;
    void inserAtLast(int num){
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
    }
    void display(){
        node temp=tail;
        while(temp!=null){
        System.out.print(temp.data+" ");
        temp=temp.pre;
        }
    }
}
public class Main
{
	public static void main(String[] args) {
		LinkedList ll=new LinkedList();
		ll.inserAtLast(2);
		ll.inserAtLast(3);
		ll.inserAtLast(4);
		ll.inserAtLast(5);
		ll.display();
	}
}
