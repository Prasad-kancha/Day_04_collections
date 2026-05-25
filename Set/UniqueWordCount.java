package Set;

import java.util.*;
public class UniqueWordCount {
     public static void main(String[] args) {
    	 Scanner sc=new Scanner(System.in);
		
    	 Set<String> words=new HashSet<>();
    	 
//    	 words.add("hello");
//    	 words.add("world");
//    	 words.add("i");
//    	 words.add("am");
//    	 words.add("prasad");
//    	 words.add("i");
//    	 words.add("prasad");
//    	 words.add("world");
//    	 
//    	 System.out.println(words.size());
//    	 
//    	 System.out.println(words);
    	 String str=sc.nextLine();
    	 String[] wordarr=str.split(" ");
    	 for(String s:wordarr) {
    		 words.add(s);
    	 }
    	 System.out.println(words);

    	 System.out.println(words.size());
    	 sc.close();
	}
}
