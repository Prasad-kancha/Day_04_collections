package Map;

import java.util.*;

public class HashmapList {
	public static void main(String[] args) {
		
		HashMap<String,String> map=new HashMap<>();
		
		map.put("England","London");
		map.put("India", "New delhi");
		map.put("America", "Washington Dc");
		map.put("Norway", "oslalo");
		map.put("Norway", "osla");

		//System.out.println(map);
		
//		for(Map.Entry<String,String> entry:map.entrySet()) {
//			System.out.println(entry);
//		}
//		
		
//		for(String i: map.keySet()) {
//			System.out.println(i);
//		}
		
//		for(String i:map.values()) {
//			System.out.println(i);
//		}
		map.remove("England");
		
		System.out.println(map.get("India"));
		
		System.out.println(map.size());
		
		
		for(String i:map.keySet()) {
			System.out.println("key is "+i+" value is "+map.get(i));
		}
	}
}
