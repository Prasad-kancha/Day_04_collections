package Strings;

import java.util.*;

public class Anagram {
  public static void main(String[] args) {
	
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter the string 1");
	  String s1=sc.next();
	  System.out.println("Enter the string 2");
	  String s2=sc.next();
	  
	  s1=s1.toLowerCase();
	  s2=s2.toLowerCase();
	  
	  char[] ch1=s1.toCharArray();
	  char[] ch2=s2.toCharArray();
	  
	  Arrays.sort(ch1);
	  Arrays.sort(ch2);
	  
	  if(ch1.length != ch2.length) {
		  System.out.println("Given two strings are not anagram Strings");
	  }
	  
	  int cnt=0;
	  
	  for(int i=0;i<ch1.length;i++) {
		  if(ch1[i]!=ch2[i]) {
			  cnt++; 
		  }
	  }
	  if(cnt>0) {
		  System.out.println("Given two strings are not anagram Strings");
	  }else {
		  System.out.println("Given two strings are anagram Strings");
	  }
	  sc.close();
}
}
