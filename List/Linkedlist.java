package List;

import java.util.*;

public class Linkedlist {
  public static void main(String[] args) {
	  LinkedList<String> subjects=new LinkedList<>();
	  subjects.add("Telugu");
	  subjects.add("English");
	  subjects.add("Hindi");
	  subjects.add("Maths");
	System.out.println(subjects);
	
	System.out.println("adding sicence to subjects: "+subjects.add("science"));
	System.out.println("final subject list is :\n"+subjects);
	
	subjects.addFirst("physics");
	System.out.println("adding physics at first: \n" + subjects);
	
	subjects.addLast("Social");
	System.out.println("social is added at last:\n" + subjects);
	
	//removing at first in linked list
	subjects.removeFirst();
	System.out.println("after removing first element list is:\n "+subjects);
	
	//removing at last in linked list
	subjects.removeLast();
	System.out.println("after removing last element list is:\n "+subjects);
		
}
}
