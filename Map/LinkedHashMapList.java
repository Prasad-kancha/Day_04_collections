package Map;

import java.util.*;
public class LinkedHashMapList {
	public static void main(String[] args) {
		
		LinkedHashMap<String,String> map=new LinkedHashMap<>();
		
		map.put("England", "London");
		map.put("India", "Delhi");
		map.put("Norway", "Osla");
		map.put("America", "Washingtown Dc");
		
//		for(String i:map.keySet()) {
//			System.out.println(i+" "+map.get(i));
//		}
		
	
		//System.out.println(map.get("India"));
		//map.clear();
		
		//System.out.println(map);
		for(String i:map.keySet()) {
			System.out.println(i);
		}
		
	}

}
