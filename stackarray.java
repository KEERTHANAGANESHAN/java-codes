import java.util.*;

class Stack{
    int top;
    int[] arr;
    int size;
    
    Stack(int size){
        this.top = -1;
        this.size = size;
        arr = new int[size];
    }
    
    boolean isEmpty(){
        return (top == -1);
    }
    
    boolean isFull(){
        return (top == size-1);
    }
    
    void push(int num){
        if(isFull()) {
            System.out.println("My St is Full.");
        }else{
            arr[++top] = num;
            System.out.println(arr[top] + " pushed");
        }
    }
    
    void pop(){
        if(isEmpty()){
            System.out.println("My st is Empty.");
        }else{
            System.out.println(arr[top--] + " is poped.");
        }
    }
}

public class Main
{
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		
		Stack st = new Stack(5);
		
		st.push(1);
		st.push(2);
		st.push(3);
		st.push(4);
		st.push(5);
		st.push(6);
		
		st.pop();
		st.pop();
		st.pop();
		st.pop();
		st.pop();
		st.pop();
	}
}
