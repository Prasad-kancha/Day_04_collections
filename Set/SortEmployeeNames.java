package Set;

import java.util.*;
public class SortEmployeeNames {
  public static void main(String[] args) {
	
	  Set<String> Employee=new TreeSet<>();
	  
	  Employee.add("prasad");
	  Employee.add("sai");
	  Employee.add("teja");
	  Employee.add("anu");
	  Employee.add("kiran");
	  
	  for(String emp:Employee) {
		  System.out.println(emp);
	  }
  }
}
