package Set;

import java.util.*;

public class LinkedhashsetLi {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		LinkedHashSet<String> list=new LinkedHashSet<>();
		list.add("samAltman");
		list.add("Elonmusk");
		list.add("dario");
		list.add("dario");
		list.add("Elonmusk");
		sc.close();
		
		for(String l:list) {
			System.out.println(l);
		}
	}
}
