package List;

import java.util.*;

public class Arraylist {
	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		
		ArrayList<String> fruits=new ArrayList<>();
		fruits.add("apple");
		fruits.add("banana");
		fruits.add("mango");
		fruits.add("cherry");
		
		System.out.println(fruits);
		
		System.out.println("accesing mango from the fruits :\n" +fruits.get(2));
		
		System.out.println("changing banana to watermelon :\n"+fruits.set(1, "watermelon"));
		System.out.println(fruits);
		
		System.out.println("removing apple from the fruits :\n"+fruits.remove(1));
		System.out.println(fruits);
		
		System.out.println("size of fruits are \n"+fruits.size());
		//sc.close();
//		
//		arraylist methods
//		.add(ele)
//		.get(ele)
//		.set(ele)
//		.remove(ele)
//		.size();
	}

}
