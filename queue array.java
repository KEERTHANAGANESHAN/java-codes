import java.util.*;

class Queue{
    int size;
    int[] arr;
    int front;
    int back;
    
    Queue(int size){
        this.size = size;
        arr = new int[size];
        this.front = -1;
        this.back = -1;
    }
    
    boolean isEmpty(){
        return (front == -1 || front > back);
    }
    
    boolean isFull(){
        return (back == size-1);
    }
    
    void enQueue(int num){
        if(isFull()){
            System.out.println("My Qu is Full.");
            return;
        }
        else{
            if(isEmpty()){
                front = 0;
                back = 0;
                arr[back] = num;
            }else{
                arr[++back] = num;
            }
            System.out.println(arr[back] + " EnQu");
        }
    }
    
    int deQueue(){
        if(isEmpty()){
            System.out.println("My Qu is Empty.");
            return 0;
        }else{
            System.out.println(arr[front] + " deQu");
            return arr[front++];
        }
    }
}

public class Main
{
	public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
     
        Queue qu = new Queue(5);
        
        qu.enQueue(1);
        qu.enQueue(2);
        qu.enQueue(3);
        qu.enQueue(4);
        qu.enQueue(5);
        qu.enQueue(6);
        qu.enQueue(7);
        
        qu.deQueue();
        qu.deQueue();
        qu.deQueue();
        qu.deQueue();
        qu.deQueue();
        qu.deQueue();
        qu.deQueue();
	}
}
