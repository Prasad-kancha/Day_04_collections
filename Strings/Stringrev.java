package Strings;

import java.util.*;

public class Stringrev {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the string ");
		String str=sc.next();
		
		StringBuilder sb=new StringBuilder(str);
		sb.reverse();
		
		System.out.println("Reverse of the string is ");
		System.out.println(sb);
		
		sc.close();
	}

}
