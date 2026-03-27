package project1;

import java.util.*;

class Node{
	
    int data;
    
    Node next;
    
    Node(int d){
    
    	data = d;
        
    	next = null;
    }
}
class stack{
   
	static Node top = null;
    
    public void push(int d){
    
    	Node n = new Node(d);
        
    	if(top == null){
        
    		top = n;
        }
        else{
            
        	n.next = top;
            
        	top = n;
        }
    }
    public void pop(){
        if(top==null){
           
        	return;
        }
        else{
            
        	top=top.next;
        }
    }
    public boolean isEmpty(){
        
    	return top==null;
    }
    public int peek(){
        
    	return top.data;
    }
}
public class Main
{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		stack s = new stack();
		
		String a = sc.next();
		
		int max=0;
		
		s.push(-1);
		
		for(int i=0;i<a.length();i++){
		
			if(a.charAt(i)=='('){
		    
				s.push(i);
		    }
			
			else{
		   
				s.pop();
		        
		        if(s.isEmpty())
		        
		        	s.push(i);
		        
		        else{
		            
		        	max = Math.max(max , i-s.peek());
		            
		        }
		    }
		}
		System.out.print(max);
	}
}