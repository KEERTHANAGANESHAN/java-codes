class node{
    int data;
    node next;
    node(int data){
        this.data=data;
        this.next=null;
    }
}
class stack{
    node head,tail,newNode;    
    boolean isEmpty(){
        return (head == null);
    }
    void push(int num){
        node newNode=new node(num);
        if(head==null){
            head=newNode;
        }
        else{
            head.next=newNode;
            newNode=head;
        }
         System.out.println(head.data + " is pushed");
    }
    void pop(){
        if(isEmpty()){
            System.out.println("We can't pop the ele");
        }else{
            System.out.println(head.data + " is removed");
            head = head.next;
        }
    }
    void peek(){
            if(isEmpty()){
                System.out.println("There is no peek");
            }else{
                System.out.println("peek : " + head.data);
            }
        }
}
public class Main
{
	public static void main(String[] args) {
	    stack st=new stack();
	    st.push(1);
		st.push(2);
		st.push(3);
		st.push(4);
		st.push(5);
		st.push(6);
		st.push(7);
		
		st.pop();
		st.peek();
		st.pop();
		st.peek();
		st.pop();
		st.peek();
		st.pop();
		st.peek();
	
	}
}
