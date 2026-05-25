package Strings;

import java.util.*;

public class AppendInsert {
     public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//System.out.println("Enter the string java");	
		//String str=sc.nextLine();
		
		StringBuilder sb=new StringBuilder();
		
		sb.append("java ");
		sb.append("is a programing language");
		
		System.out.println("after append: "+sb);
		
		sb.insert(10, "Object-oriented language");
		
		System.out.println("after insert: "+ sb);
		sc.close();
	}
}
