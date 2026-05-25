package Set;

import java.util.*;

public class HashsetEle {
   public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		
		HashSet<String> list=new HashSet<>();
		
//		list.add(sc.next());
//		list.add(sc.next());
//		list.add(sc.next());
//		list.add(sc.next());
//		
//		System.out.println(list);
		list.add("apple");
		list.add("banana");
		list.add("apple");
		list.add("banana");
		
		System.out.println("names with no duplicates");

		for(String s:list) {
			System.out.println(s);
		}
		
		//sc.close();
}

}
