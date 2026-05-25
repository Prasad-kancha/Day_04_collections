package List;

import java.util.*;

public class Practice1 {
	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		
		ArrayList<String> list=new ArrayList<>();
		list.add("sai");
		list.add("aravind");
		list.add("pavan");
		list.add("prasad");
		
		System.out.println("list of students are, before removing ");
		for(String  l:list) {
			System.out.println(l);
		}
		
		System.out.println("list of students after removing one parson: ");
		list.remove(2);
		
		for(String l:list) {
			System.out.println(l);
		}
	}

}
