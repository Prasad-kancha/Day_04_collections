package Set;

import java.util.*;
public class TreesetEle {
   public static void main(String[] args) {
	
	   Set<Integer> elements=new TreeSet<>();
	   
//	   elements.add(90);
//	   elements.add(80);
//	   elements.add(40);
//	   elements.add(100);
//	   elements.add(70);
//	   
//	   System.out.println(elements);
//	   
//	   for(int el:elements) {
//		   System.out.println(el);
//	   }
	   Scanner sc=new Scanner(System.in);
	   System.out.println("enter the number of elemets");
	   int n=sc.nextInt();
	   
	   System.out.println("enter the "+n+" number of elements");
	   
	   for(int i=0;i<n;i++) {
		   elements.add(sc.nextInt());
	   }
	   System.out.println(elements);
	   
	   for(int el:elements) {
	         System.out.println(el);
	   }
	   sc.close();
 }
}
