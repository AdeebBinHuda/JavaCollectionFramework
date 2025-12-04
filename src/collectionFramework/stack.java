package collectionFramework;

import java.util.Stack;

public class stack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Stack<String> animal=new Stack<>();
        animal.push("cat");
        animal.push("dog");
        animal.push("lion");
        animal.push("bird");
        animal.push("Eagle");
        System.out.println("Animals are:"+animal);
        System.out.println(animal.peek()) ;  //peek from the stack
        
        animal.pop();
        System.out.println(animal.peek()) ;
	}

}
