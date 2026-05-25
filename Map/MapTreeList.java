package Map;

import java.util.*;

public class MapTreeList {
   public static void main(String[] args) {
	   Map<String,String> map=new TreeMap<>();
		
		map.put("England", "London");
		map.put("India", "Delhi");
		map.put("Norway", "Osla");
		map.put("America", "Washingtown Dc");
		
//		for(String i:map.keySet()) {
//			System.out.println(i+" "+map.get(i));
//		}
		
		for(String s:map.values()) {
			System.out.println(s);
		}
}
}
