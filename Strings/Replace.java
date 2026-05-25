package Strings;

import java.util.*;

public class Replace {
   public static void main(String[] args) {
	
	   Scanner sc=new Scanner(System.in);
	   
	  // System.out.println("Enter the string");
	  // String str=sc.nextLine();
	   
	   StringBuffer sb=new StringBuffer();
	   sb.append("I like python");
	   sb.replace(7,13, "java");
	   System.out.println(sb);
	   sc.close();
}
}
