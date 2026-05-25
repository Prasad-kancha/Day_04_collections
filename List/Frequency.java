package List;

import java.util.*;
public class Frequency {
	public static void main(String[] args) {
		ArrayList<Integer> Element=new ArrayList<>();
		
		Element.add(10);
		Element.add(20);
		Element.add(30);
		Element.add(10);
		Element.add(20);
		Element.add(20);
		
		System.out.println("elements before frequency");
		System.out.println(Element);
		for(int l:Element) {
			System.out.println(l);
		}
		
		int ele=20;
		
		int freq=Collections.frequency(Element, ele);
		
		System.out.println("Element "+ ele +" is repeated "+freq+ " number of times");
		
//		HashMap<Integer,Integer> map=new HashMap<>();
//		
//		for(int i:Element) {
//			map.put(i);
//		}
	}

}
