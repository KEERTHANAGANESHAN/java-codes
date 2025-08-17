import java.util.*;

class node{
    String data;
    node next;
    node(String data){
        this.data = data;
        this.next = null;
    }
}

class Stack{
    node head,tail;
    
    boolean isEmpty(){
        return (head == null);
    }
    
    void push(String s){
        node newNode = new node(s);
        if(head == null){
            head = newNode;
            tail = newNode;
        }else{
            newNode.next = head;
            head = newNode;
        }
    }
    
    String pop(){
        if(isEmpty()) return "";
        String a = head.data;
        head = head.next;
        return a;
    }
    
    String peek(){
        if(isEmpty()) return "";
        return head.data;
    }
}

public class Main
{
    public static int prece(String ch){
        if(ch.equals("+") || ch.equals("-")) return 1;
        else if(ch.equals("*") || ch.equals("/")) return 2;
        else if(ch.equals("%") || ch.equals("^")) return 3;
        else return 0;
    }
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		Stack operator = new Stack();
		Stack operand = new Stack();
		
		String s = "a+b*(c^d-e)^(f+g*h)-i";
		
		for(int i=0;i<s.length();i++){
		    char ch = s.charAt(i);
		    
		    if(ch == '('){
		        operator.push("" + ch);
		    }
		    else if(ch == ')'){
		        while(!(operator.peek()).equals("(")){
		            String v2 = operand.pop();
                    String v1 = operand.pop();
                    String o = operator.pop();
                   operand.push(v1+v2+o);
                }
                operator.pop(); // Remove '('
		    }
		    else if(ch=='+' || ch=='-' || ch=='*' || ch=='/' || ch=='%' || ch == '^'){
		        while(!operator.isEmpty() && !((operator.peek()).equals("(")) && prece(operator.peek()) >= prece("" + ch)){
		            String v2 = operand.pop();
		            String v1 = operand.pop();
		            String o = operator.pop();
		            
		            operand.push(v1+v2+o);
		        }
		        operator.push("" + ch);
		    }
		    else{
		        operand.push("" + ch);
		    }
		}
		
		while(!operator.isEmpty()){
		    String v2 = operand.pop();
		    String v1 = operand.pop();
		    String o = operator.pop();
		            
		    operand.push(v1+v2+o);
		}
		System.out.println(operand.peek());
	}
}
