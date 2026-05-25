package List;

import java.util.*;

public class Stacklist {
   public static void main(String[] args) {
 	 
	   Stack<Integer> num=new  Stack<>();
	   
	   num.push(10);
	   num.push(20);
	   num.push(30);
	   num.push(40);
	   
	   System.out.println("stack elements are ");	   
	   System.out.println(num);
	   
	   System.out.println("getting top element");
	   System.out.println(num.peek());
	   
	   System.out.println("removing top element");
	   System.out.println(num.pop());
	   System.out.println(num);
	   
	   System.out.println(num.isEmpty());
	   
	   System.out.println(num.search(20));
   }
}
