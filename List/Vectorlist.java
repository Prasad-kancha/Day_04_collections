package List;

import java.util.*;

public class Vectorlist {
 public static void main(String[] args) {
	
	 Vector<Integer> num=new Vector<>();
	 num.add(10);
	 num.add(20);
	 num.add(30);
	 num.add(40);
	 
	 System.out.println("the numbers are: "+ num);
	 
	 System.out.println("getting second index number: \n"+ num.get(2));
	 
	 System.out.println("updating the element at first "+num.set(0, 100) );
	 System.out.println("updated list elements "+ num );
	 
	 System.out.println("removing last element "+num.remove(3));
	 System.out.println(num);
	 
	 System.out.println("size of the nums is :"+ num.size());
	 
	 System.out.println("adding element at first "+ num.firstElement());
	 
 }
}
